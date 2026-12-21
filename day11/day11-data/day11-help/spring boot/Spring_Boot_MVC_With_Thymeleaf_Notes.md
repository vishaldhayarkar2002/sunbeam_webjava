# Spring Boot & Spring MVC Study Notes (with Thymeleaf & Job Portal UserController)

## 1. What is Spring Boot?

- **Module / Project in the Spring Ecosystem:** Built on top of the core Spring Framework (`spring.io`).
- **RAD Tool:** A Rapid Application Development tool designed to accelerate building production-ready Spring applications.

### Why Use Spring Boot?

#### 1.1 Automatic Dependency Management (`pom.xml`) & Spring Boot Starters
- **Spring Boot Starters:** Predefined collections of related dependencies that simplify `pom.xml` configuration (e.g., `spring-boot-starter-web`, `spring-boot-starter-thymeleaf`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `spring-boot-starter-security`, Spring Cloud starters).
- **Version Compatibility:** Eliminates the manual effort of identifying compatible dependency versions—Spring Boot manages them automatically via `spring-boot-starter-parent`.

#### 1.2 Auto-Configuration Support
- Automatically configures Spring beans based on classpath dependencies and default properties inherited from the starter parent.
- **Examples:**
  - **Spring Web + Thymeleaf Starters:** Auto-configures MVC building blocks (`DispatcherServlet`, `HandlerMapping`, and `ThymeleafViewResolver`). No `web.xml`, `spring-servlet.xml`, or manual `ViewResolver` prefix/suffix properties are needed (defaults to `classpath:/templates/` and `.html`).
  - **Spring Data JPA Starter:**
    - Auto-configures a database connection pool (default vendor: **HikariCP**) using `application.properties` or `application.yml` in `src/main/resources`.
    - Auto-configures JPA `EntityManagerFactory` (equivalent to Hibernate's `SessionFactory`).
    - Auto-configures a `TransactionManager` bean to support annotation-based transactions (`@Transactional`).

#### 1.3 Embedded Tomcat Container
- Provides a built-in **Tomcat** server to deploy web applications and RESTful backend services directly as a standalone JAR.
- No need to install or configure an external web or application server.
- **Customizable Defaults:** Developers can override any default behavior by adding extra dependencies in `pom.xml` or custom properties in `application.properties` / `application.yml`.

#### 1.4 Production Monitoring with Spring Boot Actuator & Micrometer
- Exposes operational endpoints to monitor and manage the application in production:
  - Application health checks
  - Spring bean inspection
  - Auditing, profiling, and metrics monitoring

### Summary Formula

```text
Spring Boot = Spring Framework (DI / IoC)
            + Embedded Tomcat Container
            + Auto-Configuration Support
            - Extensive XML Configuration
```

---

## 2. Spring Boot Project Setup & Development Steps

1. **Create a New Project:**
   - Go to **File → New → Spring Starter Project**.
   - Enter **Project Name**, **Group ID**, **Artifact ID**, and **Base Package Name**.
   - Keep **Packaging** as **JAR**.
2. **Add Dependencies (`pom.xml`):**
   - **Web:** Spring Web (`spring-boot-starter-web`)
   - **Template Engine:** Thymeleaf (`spring-boot-starter-thymeleaf`)
   - **SQL:** Spring Data JPA (`spring-boot-starter-data-jpa`), MySQL Driver (`mysql-connector-j`)
   - **Developer Tools:** Spring Boot DevTools (`spring-boot-devtools`), Lombok (`lombok`)

```xml
<!-- Spring Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Thymeleaf Template Engine -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>

<!-- Spring Data JPA & MySQL -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- DevTools & Lombok -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>
```

3. **Configure Database (`src/main/resources/application.properties`):**

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
server.servlet.context-path=/jobportal
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA / Hibernate Settings
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.open-in-view=false
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

# Thymeleaf (Optional: disable template caching during development)
spring.thymeleaf.cache=false

# Server Port (Default: 8080)
# server.port=9090
```

4. **Create Thymeleaf Templates Folder:**
   - Place `.html` views inside `src/main/resources/templates/` (e.g., `src/main/resources/templates/users/login.html`). Spring Boot automatically resolves logical view names like `"users/login"` to `classpath:/templates/users/login.html`.
5. **Build & Run:**
   - Right-click project → **Run As → Maven Build...** with goals `clean compile`.
   - Right-click project → **Run As → Spring Boot App** and verify an error-free console startup.
6. **Structure Packages Under the Base Package:**
   - `controller`
   - `service`
   - `dao` (or `repository`)
   - `entities`
   - `dto` / value types

---

## 3. Migrating from Native Hibernate to JPA & Spring Data JPA

### 3.1 Migration Issue: `No CurrentSessionContext configured`
- **Symptom:** `HibernateException: No CurrentSessionContext configured` when calling `sessionFactory.getCurrentSession()` in the DAO layer.
- **Cause:** Spring Boot does not directly configure Hibernate's native APIs (`org.hibernate.SessionFactory`, `Session`, `Transaction`) by default.

### 3.2 Solution: Switch to Standard JPA (`jakarta.persistence`)
- Replace `org.hibernate.*` persistence imports with `jakarta.persistence.*`:
  - `SessionFactory` → `EntityManagerFactory`
  - `Session` → `EntityManager`
- Inject `EntityManager` in your DAO class:

```java
@Autowired // Spring annotation
private EntityManager manager;

// OR

@PersistenceContext // Standard JPA annotation (binds to L1 / session-level persistence context)
private EntityManager manager;
```

### 3.3 Simplifying the DAO Layer with Spring Data JPA
- **Why Spring Data JPA?** Standard JDBC, Hibernate, and JPA DAOs require repetitive CRUD boilerplate.
- **How It Works:**
  - Sits on top of the Spring Framework and supports both JDBC and JPA.
  - Eliminates DAO implementation classes—you only define **DAO interfaces** extending Spring Data repositories (e.g., `JpaRepository<Entity, ID>`).
  - Provides consistent, ready-made implementations backed by JPA's `EntityManager`.

---

## 4. Spring MVC Core Concepts (`@RequestParam`, Redirect, Scopes & Data Binding)

### 4.1 Binding Request Parameters (`@RequestParam`)
- Method argument-level annotation that binds incoming HTTP request parameters to controller method parameters and handles type conversion automatically.
- **Equivalent Servlet Code:**

```java
Long uid = Long.parseLong(request.getParameter("uid"));
```

- **Parameter Name Matching:** If the URL is `http://localhost:8080/jobportal/users/update?uid=1` and you write `@RequestParam Long uid1` without specifying `@RequestParam("uid")`, Spring looks for `uid1` and may throw a `MissingServletRequestParameterException` or `NullPointerException`. Always match the method parameter name to the request parameter name (or specify `@RequestParam("uid")`).

---

### 4.2 Forward vs. Redirect (PRG Pattern)
- **Problem with `forward` after state-changing operations (e.g., delete/update/register):**
  - If a delete controller method forwards directly to a list view without re-executing the list controller method, the list appears **empty** because the previous request's model attributes are out of scope (and refreshing the browser re-submits the form).
- **Solution — Use `redirect`:**

```java
return "redirect:/users/list";
```

- **How Redirect Works Behind the Scenes:**
  1. Servlet container calls `response.sendRedirect(response.encodeRedirectURL("users/list"))`.
  2. Server sends an HTTP **302 Temporary Redirect** response with `Location: users/list` and an empty body.
  3. Browser automatically issues a new `GET` request to `http://host:port/jobportal/users/list`.

---

### 4.3 Retaining State Across Requests (`Model`, `HttpSession` & `RedirectAttributes`)

| Scope / Mechanism | Lifetime | How to Use in Controller | How to Access in Thymeleaf |
| :--- | :--- | :--- | :--- |
| **Model (`Model` / `ModelMap`)** | Single request (forward) | `model.addAttribute("key", val)` | `th:text="${key}"` |
| **`HttpSession`** | Across multiple requests (login → logout) | Add `HttpSession session` as method arg; `session.setAttribute("userDetails", user)` | `th:text="${session.userDetails.firstName}"` |
| **`RedirectAttributes` (Flash)** | Survives **one redirect** only, then removed | Add `RedirectAttributes attrs` as method arg; `attrs.addFlashAttribute("msg", text)` | `th:text="${msg}"` |

#### Passing Query Parameters Across Redirects
- Store state in `HttpSession`, use flash attributes via `RedirectAttributes`, or append query parameters in the redirect URL:

```java
return "redirect:/users/list?role=" + role;
```

---

### 4.4 Two-Way Data Binding (`@ModelAttribute` & Thymeleaf Forms)
- **Problem:** When registering or updating a user, an HTML form sends many fields. Using individual `@RequestParam` annotations for every field is tedious and error-prone.
- **Solution:** Use Thymeleaf's `th:object` and `th:field` attributes along with `@ModelAttribute` to bind the entire form directly to an entity/DTO object (**Model ↔ View**).

#### Development Steps for Add / Update Forms
1. **Render Form (`GET`):** Load the existing entity from the DB (for update) or create a new instance (for registration), and place it in the `Model` map (**Model → View**).
2. **Bind in Thymeleaf:** Use `<form th:action="@{...}" th:object="${user}" method="post">` and `<input th:field="*{fieldName}"/>`.
3. **Process Submission (`POST`):** Accept `@ModelAttribute("user") LoginDetails user` in the controller method so Spring automatically populates all fields from the submitted form (**View → Model**).

#### Formatting Date & Time Fields (`@DateTimeFormat`)
- **Problem:** HTML date inputs send strings (e.g., `yyyy-MM-dd`), which Spring cannot automatically bind to `java.time.LocalDate` without format hints.
- **Solution:** Annotate temporal fields in the entity class with `@DateTimeFormat`:

```java
// For java.time.LocalDate
@DateTimeFormat(pattern = "yyyy-MM-dd")
private LocalDate dob;

// For java.time.LocalTime
@DateTimeFormat(pattern = "HH:mm:ss")
private LocalTime shiftTime;

// For java.time.LocalDateTime
@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
private LocalDateTime scheduledAt;
```

---

## 5. Job Portal Vertical Slice: `LoginDetails` Entity & `UserController`

### 5.1 `BaseEntity` (`com.jobportal.entities`)

```java
package com.jobportal.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @CreationTimestamp
    @Column(name = "created_on")
    private LocalDate createdOn;

    @Column(name = "last_updated")
    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}
```

### 5.2 `Role` Enum & `LoginDetails` Entity (`com.jobportal.entities`)

```java
package com.jobportal.entities;

public enum Role {
    ROLE_ADMIN, ROLE_CANDIDATE, ROLE_COMPANY
}
```

```java
package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "login_details")
@AttributeOverride(name = "id", column = @Column(name = "user_id"))
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = "password")
public class LoginDetails extends BaseEntity {

    @NonNull
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @NonNull
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @NonNull
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NonNull
    @Column(nullable = false)
    private String password;

    @NonNull
    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean status = true; // Soft delete flag (true = active, false = inactive)
}
```

---

### 5.3 `UserRepository` (`com.jobportal.dao`)

```java
package com.jobportal.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entities.LoginDetails;

public interface UserRepository extends JpaRepository<LoginDetails, Long> {

    // Derived finder for login authentication (active users only)
    Optional<LoginDetails> findByEmailAndPasswordAndStatusTrue(String email, String password);

    // Derived finder to fetch all active users
    List<LoginDetails> findByStatusTrue();

    // Check duplicate email before registration
    boolean existsByEmail(String email);
}
```

---

### 5.4 `UserService` & `UserServiceImpl` (`com.jobportal.service`)

```java
package com.jobportal.service;

import java.util.List;
import com.jobportal.entities.LoginDetails;

public interface UserService {
    LoginDetails authenticateUser(String email, String password);
    String registerUser(LoginDetails user);
    List<LoginDetails> getAllActiveUsers();
    LoginDetails getUserById(Long userId);
    String updateUserDetails(LoginDetails updatedUser);
    String softDeleteUser(Long userId);
}
```

```java
package com.jobportal.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.dao.UserRepository;
import com.jobportal.entities.LoginDetails;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public LoginDetails authenticateUser(String email, String password) {
        return userRepository.findByEmailAndPasswordAndStatusTrue(email, password)
                .orElseThrow(() -> new RuntimeException("Invalid email/password or inactive account!"));
    }

    @Override
    public String registerUser(LoginDetails user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered: " + user.getEmail());
        }
        user.setStatus(true);
        LoginDetails saved = userRepository.save(user);
        return "User registered successfully with ID: " + saved.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoginDetails> getAllActiveUsers() {
        return userRepository.findByStatusTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public LoginDetails getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }

    @Override
    public String updateUserDetails(LoginDetails updatedUser) {
        LoginDetails existing = getUserById(updatedUser.getId());
        // Dirty checking updates modified fields automatically on transaction commit
        existing.setFirstName(updatedUser.getFirstName());
        existing.setLastName(updatedUser.getLastName());
        existing.setRole(updatedUser.getRole());
        return "Updated user details for ID: " + existing.getId();
    }

    @Override
    public String softDeleteUser(Long userId) {
        LoginDetails user = getUserById(userId);
        user.setStatus(false); // Soft delete via JPA dirty checking
        return "Deactivated user with ID: " + userId;
    }
}
```

---

### 5.5 `UserController` (`com.jobportal.controller`)

```java
package com.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.jobportal.entities.LoginDetails;
import com.jobportal.entities.Role;
import com.jobportal.service.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 1. Render Login Page
    @GetMapping("/login")
    public String showLoginForm() {
        return "users/login"; // resolves to classpath:/templates/users/login.html
    }

    // 2. Process Login Form (@RequestParam + HttpSession + RedirectAttributes)
    @PostMapping("/login")
    public String processLogin(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               RedirectAttributes flashMap) {
        try {
            LoginDetails user = userService.authenticateUser(email, password);
            session.setAttribute("userDetails", user);
            flashMap.addFlashAttribute("message", "Welcome back, " + user.getFirstName() + "!");

            if (user.getRole() == Role.ROLE_ADMIN) {
                return "redirect:/users/list";
            } else if (user.getRole() == Role.ROLE_COMPANY) {
                return "redirect:/companies/dashboard";
            } else {
                return "redirect:/candidates/dashboard";
            }
        } catch (RuntimeException e) {
            flashMap.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/users/login";
        }
    }

    // 3. Render Registration Form (Model -> View binding)
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new LoginDetails());
        model.addAttribute("roles", new Role[]{Role.ROLE_CANDIDATE, Role.ROLE_COMPANY});
        return "users/register";
    }

    // 4. Process Registration Form (View -> Model binding via @ModelAttribute)
    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("user") LoginDetails user,
                                      RedirectAttributes flashMap) {
        try {
            String msg = userService.registerUser(user);
            flashMap.addFlashAttribute("message", msg);
            return "redirect:/users/login";
        } catch (RuntimeException e) {
            flashMap.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/users/register";
        }
    }

    // 5. List All Active Users (Admin View)
    @GetMapping("/list")
    public String listActiveUsers(Model model) {
        model.addAttribute("userList", userService.getAllActiveUsers());
        return "users/list";
    }

    // 6. Render Update User Form (Pre-populated Model -> View)
    @GetMapping("/update")
    public String showUpdateForm(@RequestParam Long userId, Model model) {
        model.addAttribute("user", userService.getUserById(userId));
        model.addAttribute("roles", Role.values());
        return "users/update";
    }

    // 7. Process Update Form (PRG Pattern)
    @PostMapping("/update")
    public String processUpdate(@ModelAttribute("user") LoginDetails user,
                                RedirectAttributes flashMap) {
        String msg = userService.updateUserDetails(user);
        flashMap.addFlashAttribute("message", msg);
        return "redirect:/users/list";
    }

    // 8. Soft Delete User (GET + Redirect to reload list)
    @GetMapping("/delete")
    public String deleteUser(@RequestParam Long userId, RedirectAttributes flashMap) {
        String msg = userService.softDeleteUser(userId);
        flashMap.addFlashAttribute("message", msg);
        return "redirect:/users/list";
    }

    // 9. Logout & Invalidate Session
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes flashMap) {
        session.invalidate();
        flashMap.addFlashAttribute("message", "You have been logged out successfully.");
        return "redirect:/users/login";
    }
}
```

---

### 5.6 Sample Thymeleaf Update Template (`src/main/resources/templates/users/update.html`)

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Update User Details</title>
</head>
<body>
    <h2>Update User Profile</h2>

    <form th:action="@{/users/update}" th:object="${user}" method="post">
        <!-- Hidden ID field so Spring binds user.id on submission -->
        <input type="hidden" th:field="*{id}" />

        <div>
            <label>First Name:</label>
            <input type="text" th:field="*{firstName}" required />
        </div>

        <div>
            <label>Last Name:</label>
            <input type="text" th:field="*{lastName}" required />
        </div>

        <div>
            <label>Email (Read-Only):</label>
            <input type="email" th:field="*{email}" readonly />
        </div>

        <div>
            <label>Role:</label>
            <select th:field="*{role}">
                <option th:each="r : ${roles}" th:value="${r}" th:text="${r}"></option>
            </select>
        </div>

        <button type="submit">Update User</button>
        <a th:href="@{/users/list}">Cancel</a>
    </form>
</body>
</html>
```
