# Hibernate Development Steps & CRUD Guide

---

## 1. Project Setup & Bootstrapping

### 1.1 Maven Project Setup
1. Directly copy and import `hibernate_template` as an existing Maven project:
   * **Force Update Maven Project**
   * **Maven Build** -> Goals: `clean compile`
   * *(Alternatively, create the Maven project from scratch as discussed.)*
2. Edit `hibernate.cfg.xml` (located in `src/main/resources`) according to your database settings (e.g., update the DB password).
3. Create the `HibernateUtils` class to build a **singleton, immutable, and inherently thread-safe** `SessionFactory` instance.

### 1.2 Confirming Hibernate Bootstrapping
Create a tester class (or JUnit test case) to confirm `SessionFactory` creation, DBCP initialization, and that Hibernate is up and running.

#### Option A: Standalone Java Application
```java
import static utils.HibernateUtils.*;
import org.hibernate.*;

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
* Run as a **Java Application** and check the console for successful startup.

#### Option B: JUnit 6 Test Case
* Use the supplied `hibernate-template` project for testing.
* Create the same package structure under `src/test/java`.
* Create a new test case with **JUnit 6**, use `assertNotNull` for `SessionFactory`, and run it as a test case.

---

## 2. Entity Mapping (Code-First Approach)

**Code-First Approach:** `POJO (Entity) ---> Database Table`

Create a POJO class (e.g., `User`) to automatically generate the `users` table with columns:
* `id` (PK), `created_on` (`date`), `last_updated` (`datetime`)
* `first_name`, `last_name`, `email`, `password`, `dob` (`date`), `phone`, `role` (`enum`), `reg_amount` (`int`)

### 2.1 JPA & Hibernate Annotations (`jakarta.persistence` & `org.hibernate.annotations`)

| Annotation | Level | Purpose |
| :--- | :--- | :--- |
| **`@Entity`** | Class | **Mandatory.** Declares the class as a JPA entity. |
| **`@Id`** | Field / Getter | **Mandatory.** Marks the primary key (PK) constraint. |
| **`@Table(name = "tbl_name")`** | Class | Specifies the custom database table name. |
| **`@GeneratedValue`** | Field / Getter | Auto-generates IDs (`AUTO`, `IDENTITY` for MySQL/MariaDB auto-increment, `TABLE`, `SEQUENCE` for Oracle).<br>*Example:* `@GeneratedValue(strategy = GenerationType.IDENTITY)` |
| **`@Column(...)`** | Field / Getter | Customizes column details (`name`, `unique`, `nullable`, `insertable`, `updatable`, `length`, `columnDefinition = "double(8,2)"`). |
| **`@Transient`** | Field / Getter | Skips the field from persistence (no column is generated in the DB table). |
| **`@Temporal`** | Field / Getter | Required only for legacy date/time APIs (`java.util.Date`, `Calendar`, `GregorianCalendar`).<br>*Note:* `LocalDate` (`date`), `LocalTime` (`time`), and `LocalDateTime` (`timestamp`/`datetime`) do **not** require `@Temporal`. |
| **`@Lob`** | Field / Getter | Maps `BLOB` (`byte[]`) and `CLOB` (`char[]`) for saving/restoring large binary or character data. |
| **`@Enumerated(EnumType.STRING)`** | Field / Getter | Stores enum names as `enum` / `varchar` instead of numeric ordinal values. |
| **`@CreationTimestamp`** | Field / Getter | Generates a creation timestamp once when an entity instance is first inserted. |
| **`@UpdateTimestamp`** | Field / Getter | Regenerates an update timestamp every time an entity instance is updated. |

### 2.2 Registering the Entity & Verifying Table Creation
1. Add the entity mapping entry inside `hibernate.cfg.xml`:
   ```xml
   <mapping class="Fully.Qualified.POJO.ClassName" />
   ```
2. Run the test case again and confirm the `users` table is created with all specified customizations.

---

## 3. Core CRUD Operations & DAO Pattern

### 3.1 DAO Architecture
1. **Create DAO Interface** (e.g., `UserDao`):
   ```java
   String registerUser(User newUser);
   ```
2. **Create DAO Implementation Class**:
   * Keep it stateless: **no data members, constructors, or cleanup methods**.
   * Directly implement CRUD methods.

### 3.2 Standard Transaction Boilerplate in CRUD Methods
1. Obtain a `Session` from `SessionFactory`:
   * `public Session getCurrentSession() throws HibernateException`
   * `public Session openSession() throws HibernateException`
2. Begin a `Transaction`:
   * `public Transaction beginTransaction() throws HibernateException`
3. Execute CRUD operations inside a `try-catch` block:
   ```java
   Session session = getSf().getCurrentSession();
   Transaction tx = session.beginTransaction();
   try {
       // Perform CRUD using Session API (persist, find, remove, JPQL, etc.)
       tx.commit();
   } catch (RuntimeException e) {
       if (tx != null) {
           tx.rollback();
       }
       throw e; // Re-throw exception to caller
   }
   ```

---

## 4. Detailed Hibernate Operations

### 4.1 Register (Sign Up) New User
* **Input:** User details (excluding `id`, `created_on`, `last_updated`).
* **Output:** Status message (`success` | `failure`).
* **Session API:**
  ```java
  public void persist(Object transientEntity) throws HibernateException
  ```
  * `transientEntity`: An entity instance not yet associated with a persistence context.
* **Testing:** Create a `main(...)`-based tester or JUnit test case to verify registration.

---

### 4.2 Get User Details by User ID
* **Input:** `userId`
* **Output:** User details on success, or error message (`null`) if not found.
* **Session API:**
  ```java
  public <T> T find(Class<T> entityClass, Object id) throws HibernateException
  ```
  * Returns `null` for an invalid ID, or a **persistent** entity reference.
  * *Example:*
    ```java
    User user = session.find(User.class, userId); // Executes SELECT
    ```
  * *(Note: Up through Hibernate 5.x, the ID property type had to implement `Serializable`.)*

---

### 4.3 Get All Users (HQL / JPQL)
* **Output:** List of all user details.
* **Overview:**
  * Uses **JPQL** (Java Persistence Query Language) or **HQL** (Hibernate Query Language, a superset of JPQL), which are database-independent.
  * Table names are replaced by **POJO class names**, and column names are replaced by **POJO property names**.
  * *SQL:* `select u.* from users u`
  * *JPQL:* `select u from User u` (`u` is an entity alias representing all properties/columns).
* **Execution Steps:**
  1. Create a `Query<T>` object via `Session`:
     ```java
     public Query<T> createQuery(String jpql, Class<T> resultClass) throws HibernateException
     ```
  2. Execute using `org.hibernate.query.Query<T>` methods:
     * **`List<T> getResultList()`**: Executes a `SELECT` query returning multiple results.
     * **`T getSingleResult()`**: Returns a single result. Throws `NoResultException` (no match), `NonUniqueResultException` (multiple matches), or `IllegalStateException` (if used for DML).
     * **`T uniqueResult()`**: Returns a single result, or `null` if no match is found (still throws `NonUniqueResultException` or `IllegalStateException`).
     * **`Stream<T> getResultStream()`**: Returns a `Stream<T>` for functional stream processing.

---

### 4.4 Filter Users by Role & Birth Date (Named IN Parameters)
* **Input:** `role` and `dob`
* **Output:** List of matching `User` entities.
* **Named IN Parameters:** While positional `?` parameters are supported, **named parameters (`:paramName`)** are recommended for readability.
  ```java
  public Query<T> setParameter(String paramName, Object paramValue) throws HibernateException
  ```

---

### 4.5 User Sign-In
* **Input:** `email`, `password`
* **Output:** User details on success, or error handling on failure.

---

### 4.6 First-Level (L1) Cache Management
* **`public void evict(Object persistentRef)`**:
  * Removes a specific persistent entity from the L1 cache (canceling any pending state changes on that entity).
* **`public void clear()`**:
  * Removes **all** persistent entities from the L1 cache.
  * The L1 cache becomes empty (not destroyed), pending changes are canceled, and the DB connection is **not** returned to DBCP yet.

---

### 4.7 Single-Column & Multi-Column Projections (DTO Pattern)

#### Single-Column Projection
* **Goal:** Display full names of all users for a specified `role`.
* **Input:** `role` -> **Output:** `List<String>`

#### Multi-Column Projection: `Object[]` vs. DTO Constructor Expression
* **Input:** `role` -> **Output:** Full name, `dob`, and `regAmount` for all matching users.

**Approach 1: `Object[]` Projection (Verbose & Error-Prone)**
```java
String jpql = "select u.firstName, u.lastName, u.dob from User u where u.role = :role";
List<Object[]> list = session.createQuery(jpql, Object[].class)
                             .setParameter("role", role1)
                             .getResultList();

// Caller must manually downcast elements:
list.forEach(o -> {
    String fn = (String) o[0];
    // ...
});
```

**Approach 2: JPQL Constructor Expression with DTO (Recommended Best Practice)**
* **Why use a DTO (Data Transfer Object)?**
  * Cleanly presents a view/projection of specific columns without downcasting.
  * Ideal for aggregate data across multiple tables, request/response payloads, and microservice communication.
* **Implementation Steps:**
  1. Create `UserDTO` with matching fields (`firstName`, `lastName`, `dob`), a parameterized constructor, and `toString()`.
  2. Use a JPQL constructor expression:
     ```java
     String jpql = "select new com.healthcare.dtos.UserDTO(u.firstName, u.lastName, u.dob) from User u where u.role = :role";
     List<UserDTO> dtos = session.createQuery(jpql, UserDTO.class)
                                 .setParameter("role", role)
                                 .getResultList();
     ```

**Multi-Table Aggregate DTO Example:**
```java
String jpql = """
    select new com.app.dtos.ApplicantDTO(
        ja.id,
        c.fullName,
        c.email,
        p.skills,
        p.experienceYears,
        p.resumeUrl,
        ja.status
    )
    from JobApplication ja
    join ja.candidate c
    join c.profile p
    where ja.job.id = :jobId and c.status = :activeSts
""";
```

**Practice Exercise (Java Record DTO):**
* **Goal:** Get list of products (`name`, `price`) manufactured before a given date.
* **Record:** `ProductDTO(String name, double price)`
* **JPQL:**
  ```java
  String jpql = "select new com.ecommerce.dtos.ProductDTO(p.prodName, p.prodPrice) from Product p where p.manuDate < :dt";
  ```

---

### 4.8 Bulk Updation (`createMutationQuery`)
* **Goal:** Apply a registration amount discount to all users with a specified `role`.
* **Input:** `role`, `discount` -> **Output:** Status message.

**Why Avoid Entity Iteration for Bulk Updates?**
```java
// Inefficient approach:
List<User> users = session.createQuery("select u from User u where u.role = :role", User.class)
                          .setParameter("role", role1)
                          .getResultList();
users.forEach(user -> user.setRegAmount(user.getRegAmount() - disc));
tx.commit();
```
* **Queries Fired:** **1 `SELECT` query + $N$ `UPDATE` queries** (one per modified entity).

**Optimal Approach: Bulk Update JPQL**
```java
String jpql = "update User u set u.regAmount = u.regAmount - :disc where u.role = :rl";
int updatedRows = session.createMutationQuery(jpql)
                         .setParameter("disc", discount)
                         .setParameter("rl", role)
                         .executeUpdate();
```
* **Queries Fired:** Only **1 `UPDATE` query**.
* **Important Note:** Direct `UPDATE` or `DELETE` JPQL queries **completely bypass the L1 cache**.

---

### 4.9 Hard Delete (Single Record Removal)
* **Goal:** Unsubscribe/delete user details by `userId`.
* **Input:** `userId` -> **Output:** Status message.
* **Lifecycle & Session API:**
  ```java
  public void remove(Object persistentEntity) throws HibernateException
  ```
  1. `session.remove(user)` marks the entity as **`REMOVED`** (not yet deleted from L1 cache or DB).
  2. Upon `tx.commit()`:
     * `session.flush()` triggers automatic dirty checking and executes the SQL `DELETE`.
     * `session.close()` destroys the L1 cache, returns the DB connection to DBCP, and leaves the Java object in the **`TRANSIENT`** state.

---

### 4.10 Bulk Deletion (`createMutationQuery`)
* **Goal:** Delete all users under a specified `role` whose `regAmount` is less than a given `amount`.
* **Input:** `role`, `amount` -> **Output:** Status message.
* **Implementation:**
  ```java
  String jpql = "delete from User u where u.role = :role and u.regAmount < :amt";
  int deletedCount = session.createMutationQuery(jpql)
                            .setParameter("role", role1)
                            .setParameter("amt", amount)
                            .executeUpdate();
  ```

---

## 5. Advanced Querying Mechanisms

### 5.1 Named Queries (`@NamedQuery`)
* **How it Works:** Static, pre-defined JPQL/HQL declared directly on the `@Entity` class. Hibernate validates the query syntax at startup when building the `SessionFactory`.
* **Goal:** Count the number of users under a specified role.

1. **Declare on Entity:**
   ```java
   @Entity
   @Table(name = "users")
   @NamedQuery(
       name = "User.countByRole",
       query = "select count(u) from User u where u.role = :rl"
   )
   public class User { ... }
   ```
2. **Execute in DAO:**
   ```java
   Long count = session.createNamedQuery("User.countByRole", Long.class)
                       .setParameter("rl", Role.CANDIDATE)
                       .getSingleResult();
   ```

---

### 5.2 Native SQL Queries (`createNativeQuery`)
* **How it Works:** Executes raw, database-specific SQL directly against physical table and column names. Useful for complex reporting, DB-specific functions, or performance tuning.
* **Goal:** Find user counts grouped by role.

```java
String sql = """
    select u.role, count(u.id) from users u group by u.role
""";

@SuppressWarnings("unchecked")
List<Object[]> stats = session.createNativeQuery(sql).getResultList();
for (Object[] row : stats) {
    String role = (String) row[0];
    Long total = Long.parseLong(row[1].toString());
}
```

---

### 5.3 JPA Criteria Query (`CriteriaBuilder` — Dynamic Type-Safe Search)
* **How it Works:** Builds queries programmatically using Java objects (`CriteriaBuilder`, `CriteriaQuery`, `Root`, `Predicate`) instead of error-prone string concatenation. **Ideal for search screens with optional filter fields.**
* **Goal:** Dynamically filter users by mandatory `role`, optional `minRegAmount`, and optional `earliestDob`, ordered by `firstName`.

```java
// 1. Initialize CriteriaBuilder, CriteriaQuery, and Root
CriteriaBuilder cb = session.getCriteriaBuilder();
CriteriaQuery<User> cq = cb.createQuery(User.class);
Root<User> root = cq.from(User.class);

// 2. Collect dynamic predicates
List<Predicate> predicates = new ArrayList<>();

// Mandatory filter: userRole = :role
predicates.add(cb.equal(root.get("userRole"), role));

// Optional filter: regAmount >= :minRegAmount
if (minRegAmount != null) {
    predicates.add(cb.greaterThanOrEqualTo(root.get("regAmount"), minRegAmount));
}

// Optional filter: dob >= :earliestDob (on or after earliestDob)
if (earliestDob != null) {
    predicates.add(cb.greaterThanOrEqualTo(root.get("dob"), earliestDob));
}

// 3. Combine predicates with AND, apply ordering, and execute query
cq.select(root)
  .where(cb.and(predicates.toArray(new Predicate[0])))
  .orderBy(cb.asc(root.get("firstName")));

List<User> users = session.createQuery(cq).getResultList();
```
