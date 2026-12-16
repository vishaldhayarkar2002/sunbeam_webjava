# Hibernate Architecture & Development Study Guide

---

## 1. Overview & Architecture

### What is Hibernate?
* **ORM (Object-Relational Mapping) Tool:** Complete solution to manage automatic database persistence in Java.
* **JPA Implementor:** Most popular implementation of the **Jakarta Persistence API (JPA)** (`jakarta.persistence` / legacy `javax.persistence`), alongside providers like EclipseLink, TopLink, OpenJPA/Kodo, and JDO.
* **Java Persistence Evolution:** `JDBC` -> `Native Hibernate` -> `JPA` -> `Spring Data JPA` (Spring Boot uses Hibernate as its default persistence provider).
* **Open Source:** Founded by Gavin King; acts as an intermediate persistence layer between Java applications (standalone or web) and relational databases.

### Why Use Hibernate?
1. **Lightweight & Open Source:** Minimal JAR footprint with powerful persistence capabilities.
2. **Multi-Level Caching:** Supports **L1 Cache** (Session-level), **L2 Cache** (SessionFactory-level), and **Query Cache** for faster performance.
3. **Automatic Table Creation:** Code-first schema generation (`POJO -> Table`).
4. **Simplified Joins & Relationships:** Automates complex entity associations and join queries.
5. **100% Database Independence:** Developers write object-oriented queries (**HQL** or **JPQL**), which Hibernate translates into DB-specific SQL via the configured **SQL Dialect**.
6. **Eliminates JDBC Boilerplate:** Automates connection setup, `PreparedStatement` creation, parameter binding, `ResultSet` iteration, and POJO mapping.
7. **Built-in Connection Pooling (DBCP):** Maintains a pool of reusable database connections instead of opening a fresh physical connection per request via `DriverManager`.
8. **Solves Object-Relational Impedance Mismatch:** Bridges Java object graphs (inheritance, polymorphism, associations) with RDBMS tables, foreign keys, and join tables.
9. **Exception Translation:** Converts checked `SQLException`s into unchecked `org.hibernate.HibernateException`s.
10. **Fluent Method Chaining:** Clean, readable builder and query APIs.

### Core Architectural Components

| Component | Package / Class | Scope & Thread Safety | Role & Responsibilities |
| :--- | :--- | :--- | :--- |
| **`Configuration`** | `org.hibernate.cfg.Configuration` | Bootstrapping only | Parses `hibernate.cfg.xml` properties and entity mappings to build the `SessionFactory`. |
| **`SessionFactory`** | `org.hibernate.SessionFactory` | Singleton per DB/App; immutable & **thread-safe** | Heavyweight factory representing the DBCP; dispenses `Session` instances and manages the optional **L2 Cache**. |
| **`Session`** | `org.hibernate.Session` | Per-request / per-unit-of-work; lightweight & **thread-unsafe** | Main runtime CRUD & query interface; wraps a pooled DB connection and inherently maintains the **L1 Cache** (Persistence Context). |
| **`Transaction`** | `org.hibernate.Transaction` | Per-unit-of-work | Demarcates atomic database transactions (`beginTransaction()`, `commit()`, `rollback()`). |
| **`Query`** | `org.hibernate.query.Query<T>` | Per-query | Executes type-safe HQL/JPQL queries and mutations (`getResultList()`, `getSingleResult()`, `executeUpdate()`). |

### Layer Portability (Native Hibernate vs. JPA)
* **POJO / Entity Layer (`jakarta.persistence.*`):** Vendor-independent (100% JPA-compliant).
* **DAO Layer (`SessionFactory`, `Session`, `Transaction`, `Query`):** Native Hibernate-specific.
* **Utils Layer (`Configuration`, `SessionFactory`):** Native Hibernate-specific.

---

## 2. Project Setup & Bootstrapping

### Step 1: Import & Build Maven Project
1. Import `hibernate_template` as an existing Maven project (or create from scratch).
2. Run **Maven -> Update Project (Force Update)** and execute Maven goals: `clean compile`.

### Step 2: Configure `hibernate.cfg.xml` (`src/main/resources`)
* Update database connection URL, username, password, and SQL dialect.
* Key properties:
  * `hibernate.hbm2ddl.auto=update` — Creates tables automatically if missing; preserves and updates existing tables if already present.
  * `hibernate.current_session_context_class=thread` — Binds `getCurrentSession()` lifecycle to the current execution thread.

### Step 3: Create `HibernateUtils`
Build a singleton, immutable, thread-safe `SessionFactory` inside a `static` initializer block:

```java
package utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {
    private static final SessionFactory factory;

    static {
        System.out.println("In static init block: bootstrapping Hibernate...");
        factory = new Configuration()
                .configure() // Loads hibernate.cfg.xml properties & mappings
                .buildSessionFactory();
    }

    public static SessionFactory getSf() {
        return factory;
    }
}
```

### Step 4 & 5: Verify Bootstrapping (Tester or JUnit 6)
Run a standalone `main()` class or a **JUnit 6** test case under `src/test/java` using `assertNotNull(HibernateUtils.getSf())` to confirm `SessionFactory` creation and DBCP startup:

```java
import static utils.HibernateUtils.getSf;
import org.hibernate.SessionFactory;

public class TestHibernate {
    public static void main(String[] args) {
        try (SessionFactory sf = getSf()) {
            System.out.println("Hibernate up & running");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

---

## 3. Entity Mapping (Code-First: `POJO -> Table`)

### Step 6: Create `User` Entity & Register Mapping
Map the `User` POJO (`user_id`, `created_on`, `last_updated`, `full_name`, `email`, `password`, `dob`, `phone`, `role`, `reg_amount`) using `jakarta.persistence` and Hibernate annotations:

#### Mandatory Annotations
* `@Entity` (Class-level) — Marks the class as a persistent JPA entity.
* `@Id` (Field or getter-level) — Designates the Primary Key (PK).

#### Customization & Lifecycle Annotations
* `@Table(name = "users")` — Customizes the database table name.
* `@GeneratedValue(strategy = GenerationType.IDENTITY)` — Auto-generates PKs (`IDENTITY` for MySQL/MariaDB auto-increment; also `AUTO`, `SEQUENCE`, `TABLE`).
* `@Column(name, unique, nullable, insertable, updatable, length, columnDefinition)` — Customizes column constraints and DDL definitions (e.g., `columnDefinition = "double(8,2)"`).
* `@Enumerated(EnumType.STRING)` — Persists enum names as strings/enums instead of integer ordinals.
* `@CreationTimestamp` — Automatically sets the creation timestamp once on `INSERT`.
* `@UpdateTimestamp` — Automatically updates the timestamp on every `UPDATE`.
* `@Lob` — Maps large binary (`byte[]` -> `BLOB`) or character (`char[]` -> `CLOB`) data.
* `@Transient` — Excludes a field from persistence (no column created).
* `@Temporal` — Required only for legacy `java.util.Date` / `Calendar` types *(not needed for `LocalDate`, `LocalTime`, or `LocalDateTime`)*.

#### Register Entity in `hibernate.cfg.xml`
```xml
<mapping class="com.app.pojos.User"/>
```
Re-run the test case to verify automatic creation of the `users` table.

---

## 4. Session Lifecycle, Transactions & Persistence States

### `openSession()` vs. `getCurrentSession()`

| Feature | `sf.openSession()` | `sf.getCurrentSession()` (with `thread` context) |
| :--- | :--- | :--- |
| **Session Creation** | Always opens a brand-new `Session`. | Returns an existing `Session` bound to the current thread, or creates a new one if none exists. |
| **Closing Behavior** | Must be closed manually in a `finally` block or try-with-resources. | **Automatically closed** at the transaction boundary (`tx.commit()` or `tx.rollback()`). |

### Standard DAO Transaction Boilerplate
DAO implementation classes should remain stateless (no instance fields, constructors, or cleanup methods):

```java
Session session = getSf().getCurrentSession();
Transaction tx = session.beginTransaction();
try {
    // Perform CRUD / JPQL operations using session
    tx.commit();
} catch (RuntimeException e) {
    if (tx != null) {
        tx.rollback();
    }
    throw e;
}
```

### Internal Behavior on `commit()` vs. `rollback()`
* **On `tx.commit()`:**
  1. **`session.flush()` (Automatic Dirty Checking):** Synchronizes L1 cache state with the database:
     * New persistent entity -> fires `INSERT`
     * Modified persistent entity -> fires `UPDATE`
     * Entity marked for removal -> fires `DELETE`
  2. **`session.close()`:** Destroys the L1 cache, returns the pooled DB connection to DBCP, and closes the `Session`.
* **On `tx.rollback()`:**
  1. Skips `flush()` and calls **`session.close()`**, destroying the L1 cache and returning the DB connection to the pool.

### L1 Cache Management APIs
* `session.evict(persistentRef)` — Removes a specific entity from the L1 cache, discarding unsaved changes for that instance.
* `session.clear()` — Clears all entities from the L1 cache without closing the session or releasing the DB connection.

---

## 5. CRUD Operations & JPQL/HQL Lab Reference

### 5.1 Register (Sign Up) New User
* **Session API:** `session.persist(newUser)` — Transitions `newUser` from **TRANSIENT** to **PERSISTENT** state and schedules an `INSERT` on commit.

### 5.2 Get User Details by ID
* **Session API:** `User user = session.find(User.class, userId);` (also `get` / `load`).
* **Returns:** The persistent `User` instance if found, or `null` if the ID does not exist.

### 5.3 Get All Users (HQL / JPQL)
* **HQL:** `from User`
* **JPQL:** `select u from User u` *(uses POJO class and property names instead of SQL table/column names)*
* **Execution:**
  ```java
  List<User> users = session.createQuery("select u from User u", User.class)
                            .getResultList();
  ```
* **Single-Result Query Methods on `Query<T>`:**
  * `getResultList()` — Returns `List<T>`.
  * `getSingleResult()` — Returns `T`; throws `NoResultException` (0 rows), `NonUniqueResultException` (>1 rows), or `IllegalStateException` (DML).
  * `uniqueResult()` — Returns `T` or `null` if no match; throws `NonUniqueResultException` if >1 rows.
  * `getResultStream()` — Returns a Java `Stream<T>`.

### 5.4 Filter Users by Role & Birth Date (Named Parameters)
Use named IN parameters (`:paramName`) for readability and safety:
```java
String jpql = "select u from User u where u.role = :rl and u.dob > :dt";
List<User> list = session.createQuery(jpql, User.class)
                         .setParameter("rl", role)
                         .setParameter("dt", dob)
                         .getResultList();
```

### 5.5 User Sign-In
* Query by `email` and `password` using `getSingleResult()` (handle `NoResultException` for invalid credentials) and manage L1 cache state with `evict()` / `clear()` if needed.

### 5.6 Single-Column Projection (Last Names by Role)
```java
String jpql = "select u.lastName from User u where u.role = :rl";
List<String> lastNames = session.createQuery(jpql, String.class)
                                .setParameter("rl", role)
                                .getResultList();
```

### 5.7 Multi-Column Projection with DTO Constructor Expression
Instead of returning `List<Object[]>` and manually downcasting elements, project directly into a **DTO (Data Transfer Object)** class or Java `record`:

1. **Create DTO (`com.app.dtos.UserDTO`):** Include matching fields (`firstName`, `lastName`, `dob`), a parameterized constructor, and `toString()`.
2. **Execute Constructor Expression Query:**
   ```java
   String jpql = "select new com.app.dtos.UserDTO(u.firstName, u.lastName, u.dob) " +
                 "from User u where u.role = :role";
   List<UserDTO> dtos = session.createQuery(jpql, UserDTO.class)
                               .setParameter("role", role)
                               .getResultList();
   ```

### 5.8 Bulk Update (Apply Discount by Role)
* **Why Avoid Fetching + Dirty Checking for Bulk Updates:** Fetching `N` entities and modifying them in a loop executes `1 SELECT + N UPDATE` statements.
* **Preferred Bulk Mutation Approach:** Use `createMutationQuery(...)` and `executeUpdate()`:
  ```java
  String jpql = "update User u set u.regAmount = u.regAmount - :disc where u.role = :rl";
  int updatedRows = session.createMutationQuery(jpql)
                           .setParameter("disc", discount)
                           .setParameter("rl", role)
                           .executeUpdate();
  ```
* **Important Caveat:** Bulk JPQL `UPDATE` and `DELETE` queries **completely bypass the L1 cache**.

### 5.9 Hard Delete Single User
```java
User user = session.find(User.class, userId);
if (user != null) {
    session.remove(user); // Transitions entity to REMOVED state; fires DELETE on commit
}
```
* Upon `tx.commit()`, `flush()` executes the SQL `DELETE`, `close()` destroys the L1 cache, and the entity becomes **TRANSIENT**.

### 5.10 Bulk Delete Users by Role & Amount Threshold
```java
String jpql = "delete from User u where u.role = :role and u.regAmount < :amt";
int deletedRows = session.createMutationQuery(jpql)
                         .setParameter("role", role)
                         .setParameter("amt", amount)
                         .executeUpdate();
```
