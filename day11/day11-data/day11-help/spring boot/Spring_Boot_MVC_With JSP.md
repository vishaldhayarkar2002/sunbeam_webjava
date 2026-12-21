# Spring Boot & Spring MVC Study Notes

## 1. What is Spring Boot?

- **Module / Project in the Spring Ecosystem:** Built on top of the core Spring Framework (`spring.io`).
- **RAD Tool:** A Rapid Application Development tool designed to accelerate building production-ready Spring applications.

### Why Use Spring Boot?

#### 1.1 Automatic Dependency Management (`pom.xml`) & Spring Boot Starters
- **Spring Boot Starters:** Predefined collections of related dependencies that simplify `pom.xml` configuration (e.g., `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `spring-boot-starter-security`, Spring Cloud starters).
- **Version Compatibility:** Eliminates the manual effort of identifying compatible dependency versions—Spring Boot manages them automatically via `spring-boot-starter-parent`.

#### 1.2 Auto-Configuration Support
- Automatically configures Spring beans based on classpath dependencies and default properties inherited from the starter parent.
- **Examples:**
  - **Spring Web Starter:** Auto-configures MVC building blocks (`DispatcherServlet`, `HandlerMapping`, `ViewResolver`). No `web.xml` or `spring-servlet.xml` is needed.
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
   - Keep **Packaging** as **JAR** (even for Spring MVC web applications).
2. **Add Dependencies:**
   - **Web:** Spring Web
   - **SQL:** Spring Data JPA, MySQL Driver
   - **Developer Tools:** Spring Boot DevTools, Lombok
3. **Configure Database (`src/main/resources/application.properties`):**

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/ems?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
server.servlet.context-path=/ems
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA / Hibernate Settings
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.open-in-view=false
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

# Server Port (Default: 8080)
# server.port=9090
```

4. **Configure Spring MVC with JSP View Layer (Optional — JSP Projects Only):**
   - Add the following JSP/JSTL dependencies in `pom.xml`:

```xml
<!-- Additional dependencies for JSP -->
<dependency>
    <groupId>org.apache.tomcat.embed</groupId>
    <artifactId>tomcat-embed-jasper</artifactId>
</dependency>

<!-- JSTL Support -->
<dependency>
    <groupId>jakarta.servlet.jsp.jstl</groupId>
    <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
</dependency>
<dependency>
    <groupId>org.glassfish.web</groupId>
    <artifactId>jakarta.servlet.jsp.jstl</artifactId>
</dependency>

<!-- Servlet API provided by the container -->
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <scope>provided</scope>
</dependency>
```

   - Configure the `ViewResolver` prefix and suffix in `application.properties`:

```properties
# Spring MVC ViewResolver
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

5. **Create View Folders (or Import Template):**
   - Create `src/main/webapp/WEB-INF/views/` manually, **or** import `spring_boot_mvc_template` into your workspace, update the DB password in `application.properties`, and run **Maven → Update Project (Force Update)**.
6. **Build & Run:**
   - Right-click project → **Run As → Maven Build...** with goals `clean compile`.
   - Right-click project → **Run As → Spring Boot App** and verify an error-free console startup.
7. **Structure Packages Under the Base Package:**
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

## 4. Employee Management System (EMS) Case Study: Spring MVC Flow

### 4.1 Listing Departments & Employees (`@RequestParam`)
1. `HomeController` renders `home.jsp`.
2. Clicking the departments link triggers `DepartmentController` → calls `findAll()` via Spring Data JPA → renders `list.jsp` containing a form with a department dropdown (`<select>`) and submit button.
3. **Form Submission Request:**
   - **URL:** `http://localhost:8080/ems/employees/list`
   - **HTTP Method:** `POST`
   - **Payload:** `deptId=3`
   - **Response:** Lists all employees belonging to the selected department.

#### `@RequestParam` Annotation
- Method argument-level annotation that binds incoming HTTP request parameters to controller method parameters and handles type conversion automatically.
- **Equivalent Servlet Code:**

```java
Long uid = Long.parseLong(request.getParameter("uid"));
```

- **Parameter Name Matching:** If the URL is `http://localhost:8080/ems/emps/update?uid=1` and you write `@RequestParam Long uid1` without specifying `@RequestParam("uid")`, Spring looks for `uid1` and may fail/throw a `NullPointerException`. Always match the method parameter name to the request parameter name (or specify `@RequestParam("uid")`).

---

### 4.2 Deleting an Employee: Forward vs. Redirect (PRG Pattern)
- **Delete Link Request:**
  - **URL:** `http://localhost:8080/ems/employees/delete?empId=8`
  - **HTTP Method:** `GET`
- **Problem with `forward`:**
  - If the delete controller method forwards directly to `emps/list` without re-executing the employee list controller method, the list appears **empty** because the previous request's model attributes are out of scope.
- **Solution — Use `redirect`:**

```java
return "redirect:/employees/list";
```

- **How Redirect Works Behind the Scenes:**
  1. Servlet container calls `response.sendRedirect(response.encodeRedirectURL("employees/list"))`.
  2. Server sends an HTTP **302 Temporary Redirect** response with `Location: employees/list` and an empty body.
  3. Browser automatically issues a new `GET` request to `http://host:port/ems/employees/list`.

---

### 4.3 Retaining State Across Requests (`HttpSession` & `RedirectAttributes`)

| Scope / Mechanism | Lifetime | How to Use in Controller | How to Access in JSP |
| :--- | :--- | :--- | :--- |
| **Model (`Model` / `ModelMap`)** | Single request (forward) | `model.addAttribute("key", val)` | `${requestScope.key}` or `${key}` |
| **`HttpSession`** | Across multiple requests (login → logout) | Add `HttpSession session` as method arg; `session.setAttribute("deptId", id)` | `${sessionScope.deptId}` |
| **`RedirectAttributes` (Flash)** | Survives **one redirect** only, then removed | Add `RedirectAttributes attrs` as method arg; `attrs.addFlashAttribute("msg", text)` | `${requestScope.msg}` |

#### Passing `deptId` Across Redirects
- Store `deptId` in `HttpSession`, or append it as a query string parameter in the redirect URL:

```java
return "redirect:/employees/list?deptId=" + deptId;
```

---

### 4.4 Two-Way Data Binding (`@ModelAttribute` & Spring Form Tags)
- **Problem:** When adding or updating an employee, a form sends many fields. Using individual `@RequestParam` annotations for every field is tedious and error-prone.
- **Solution:** Use Spring's form tag library (`<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>`) along with `@ModelAttribute` to bind the entire form directly to an `Employee` object (**Model ↔ View**).

#### Development Steps for Add / Update Employee Forms
1. **Render Form (`GET`):** Load the existing `Employee` from the DB (for update) or create an empty `new Employee()` (for add), and place it in the `Model` map (**Model → View**).
2. **Bind in JSP:** Use `<form:form modelAttribute="employee">` and `<form:input path="fieldName"/>` tags.
3. **Process Submission (`POST`):** Accept `@ModelAttribute Employee emp` in the controller method so Spring automatically populates all fields from the submitted form (**View → Model**).

#### Formatting Date & Time Fields (`@DateTimeFormat`)
- **Problem:** HTML date inputs send strings (e.g., `yyyy-MM-dd`), which Spring cannot automatically bind to `java.time.LocalDate` without format hints.
- **Solution:** Annotate the temporal fields in the `Employee` entity class with `@DateTimeFormat`:

```java
// For java.time.LocalDate
@DateTimeFormat(pattern = "yyyy-MM-dd")
private LocalDate joinDate;

// For java.time.LocalTime
@DateTimeFormat(pattern = "HH:mm:ss")
private LocalTime shiftTime;

// For java.time.LocalDateTime
@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
private LocalDateTime joinDateTime;
```
