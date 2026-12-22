# Spring Data JPA with Spring Boot 4 — Study & Reference Notes

---

## 1. Overview & Architecture

**Spring Data** is an umbrella project built on top of the core Spring Framework that simplifies data access across relational and non-relational stores (e.g., **Spring Data JPA**, **Spring Data JDBC**).

### Why Use Spring Data JPA?
* **Eliminates DAO Implementation Classes:** You only declare repository interfaces; Spring Data generates the implementations automatically.
* **Standardized `EntityManager` Abstraction:** Provides consistent, production-tested implementations over JPA's `EntityManager` API.
* **Zero Boilerplate:** Removes repetitive CRUD, pagination, sorting, and transaction wiring code.
* **Automatic Exception Translation:** Internally backed by `@Repository` (`SimpleJpaRepository`), translating persistence provider exceptions into Spring's unified `DataAccessException` hierarchy.

### What's New & Modernized in Spring Boot 4 / Spring Data 4 (v2026.0+)
* **Baseline Requirements:** Java 17 minimum (**Java 21 / Java 25 recommended**) and **Jakarta EE 11** (`jakarta.persistence.*`).
* **Modular Auto-Configuration:** Spring Boot 4 splits auto-configuration into focused modules (`spring-boot-starter-data-jpa`).
* **Ahead-of-Time (AOT) Repository Support:** Works with Spring Boot 4 `process-aot` to pre-generate repository query implementations at build time and fail fast on invalid queries.
* **JSpecify Null-Safety:** Uses standard `@Nullable` / `@NonNull` annotations across repository APIs for compile-time null safety.
* **Type-Safe Property Paths:** Supports type-safe property references alongside derived method names to reduce fragile string-based property paths.

### Official Documentation Links
* **Spring Data JPA API Docs:** https://docs.spring.io/spring-data/jpa/docs/current/api/
* **Spring Data JPA Reference Docs:** https://docs.spring.io/spring-data/jpa/reference/
* **Spring Framework 7 API Docs:** https://docs.spring.io/spring-framework/docs/current/javadoc-api/

---

## 2. Repository Interface Hierarchy

Spring Data JPA organizes repository capabilities into a clean inheritance hierarchy (`org.springframework.data...`):

```text
Repository<T, ID>                         (Marker Interface)
 ├── CrudRepository<T, ID>                (Basic CRUD returning Iterable)
 │    └── ListCrudRepository<T, ID>       (CRUD returning List)
 ├── PagingAndSortingRepository<T, ID>    (Sorting & Pagination)
 │    └── ListPagingAndSortingRepository<T, ID>
 └── JpaRepository<T, ID>                 (JPA-specific batch ops, flush, references; extends ListCrudRepository & ListPagingAndSortingRepository)
```

### 1. `Repository<T, ID>`
* Generic marker interface (`T` = Entity type, `ID` = Primary key type).
* Used when you want to expose only a restricted set of query methods (e.g., read-only repositories).

### 2. `CrudRepository<T, ID>` & `ListCrudRepository<T, ID>`
Provides standard CRUD operations (`ListCrudRepository` returns `List<T>` instead of `Iterable<T>` for `findAll`, `findAllById`, and `saveAll`):

| Method | Description |
| :--- | :--- |
| `T save(T entity)` | Persists a **transient** entity (`null` ID $\rightarrow$ `INSERT`) or merges a **detached** entity (existing ID $\rightarrow$ `UPDATE`) via `EntityManager.merge()`. Returns the managed entity. |
| `List<S> saveAll(Iterable<S> entities)` | Saves or updates all given entities (`ListCrudRepository`). |
| `Optional<T> findById(ID id)` | Returns an `Optional` holding the entity if found, or `Optional.empty()` otherwise. |
| `boolean existsById(ID id)` | Checks whether an entity with the given ID exists. |
| `List<T> findAll()` | Returns all entities (`ListCrudRepository`). |
| `List<T> findAllById(Iterable<ID> ids)` | Returns all entities matching the given IDs. |
| `long count()` | Returns the total number of entities. |
| `void deleteById(ID id)` | Deletes the entity with the given ID. |
| `void delete(T entity)` | Deletes a given entity instance. |
| `void deleteAll(Iterable<? extends T> entities)` | Deletes the specified entities. |
| `void deleteAll()` | Deletes all managed entities (fetches and removes individually, triggering JPA lifecycle callbacks). |

#### Handling `Optional<T>` with `orElseThrow`
```java
@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid product ID: " + productId));
    }
}
```

### 3. `PagingAndSortingRepository<T, ID>` & `ListPagingAndSortingRepository<T, ID>`
Adds support for sorting and pagination (splitting large datasets into fixed-size pages):
* `List<T> findAll(Sort sort)`
* `Page<T> findAll(Pageable pageable)`

### 4. `JpaRepository<T, ID>`
The standard super-interface for JPA repositories. Inherits from `ListCrudRepository`, `ListPagingAndSortingRepository`, and `QueryByExampleExecutor`:

| Method | Description |
| :--- | :--- |
| `void flush()` | Flushes all pending changes in the persistence context to the database immediately. |
| `S saveAndFlush(S entity)` | Saves an entity and flushes changes immediately. |
| `void deleteAllInBatch()` | Deletes all rows using a single bulk JPQL `DELETE` query (bypasses persistence context and entity lifecycle callbacks). |
| `void deleteAllInBatch(Iterable<T> entities)` | Deletes the given entities in a single bulk query *(replaces deprecated `deleteInBatch`)*. |
| `void deleteAllByIdInBatch(Iterable<ID> ids)` | Deletes entities by their IDs in a single bulk query. |
| `T getReferenceById(ID id)` | Returns a lazy proxy reference without hitting the database until accessed *(replaces deprecated `getOne` / `getById`)*. |
| `List<S> findAll(Example<S> example)` | Performs Query-by-Example (QBE) lookups. |

### 5. Default Runtime Implementation: `SimpleJpaRepository<T, ID>`
* Concrete class provided by Spring Data JPA (`org.springframework.data.jpa.repository.support.SimpleJpaRepository`).
* Annotated with `@Repository` and class-level `@Transactional(readOnly = true)` (write methods like `save` and `delete` override this with `@Transactional`).

---

## 3. Three Levels of Query Support in Spring Data JPA

### Level 1: Built-in Inherited CRUD & Pagination APIs
Ready-to-use methods inherited from `JpaRepository` and implemented by `SimpleJpaRepository`:
```java
public interface ProductRepository extends JpaRepository<Product, Long> {
}
```

---

### Level 2: Derived Query Methods (Method Name Parsing)
Spring Data parses method names starting with `findBy`, `readBy`, `queryBy`, `countBy`, `existsBy`, or `deleteBy` and generates the query automatically (at runtime via proxies, or at build time via AOT).

#### Basic & Multi-Property Finders
```java
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    List<Department> findByLocation(String location);
}

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailAndPassword(String email, String password);
    List<User> findByDobBetween(LocalDate start, LocalDate end);
}
```

#### Keywords, Nested Properties & Result Limiting
```java
public interface PersonRepository extends JpaRepository<Person, Long> {
    Customer findByName(String name);
    List<Person> findByAddressAndLastname(String address, String lastname);

    // Distinct & Case-Insensitive matching
    List<Person> findDistinctPeopleByLastnameOrFirstname(String lastname, String firstname);
    List<Person> findByLastnameIgnoreCase(String lastname);

    // Static ordering
    List<Person> findByLastnameOrderByFirstnameAsc(String lastname);

    // Nested property traversal (person.address.zipCode)
    List<Person> findByAddressZipCode(String zipCode);

    // Limiting results with First / Top
    User findFirstByOrderByLastnameAsc();
    User findTopByOrderByAgeDesc();
    Page<User> queryFirst10ByLastname(String lastname, Pageable pageable);
    Slice<User> findTop3ByLastname(String lastname, Pageable pageable);
    List<User> findFirst10ByLastname(String lastname, Sort sort);
}
```

---

### Level 3: Custom Queries with `@Query` (JPQL & Native SQL)
Use `@Query` when query logic is too complex for derived method names or when projecting directly into DTOs.

#### 1. JPQL Constructor Expression (DTO Projection)
Given `Category` ($1$) $\longleftarrow$ `Product` ($*$) (unidirectional `@ManyToOne`):
```java
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
           SELECT new com.app.dtos.ProductDTO(p.name, p.stock, p.price)
           FROM Product p
           WHERE p.myCategory.name = :nm
           """)
    List<ProductDTO> getProductDetailsByCategoryName(@Param("nm") String catName);
}
```

#### 2. Named Parameters (`@Param` vs. Parameter Name Matching)
With `-parameters` compiler flag enabled (default in Spring Boot), `@Param` is optional if the method parameter name matches the `:param` placeholder:
```java
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE u.emailAddress = :em")
    Optional<User> fetchUserByEmailAddress(@Param("em") String email);

    // Shortcut: parameter name matches ':em'
    @Query("SELECT u FROM User u WHERE u.emailAddress = :em")
    Optional<User> findUserByEmail(String em);

    @Query("SELECT p FROM Person p WHERE LOWER(p.name) = LOWER(:nm)")
    Optional<Person> retrieveByName(String nm);
}
```

#### 3. Bulk Update & Delete Queries (`@Modifying` + `@Transactional`)
DML queries (`UPDATE` / `DELETE`) require `@Modifying` and an active transaction (`@Transactional` on the service or repository method):
```java
public interface UserRepository extends JpaRepository<User, Long> {

    @Modifying
    @Transactional
    @Query("DELETE FROM User u WHERE u.role = :rl")
    int deleteInBulkByRole(@Param("rl") UserRole role);

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.firstname = ?1 WHERE u.lastname = ?2")
    int setFixedFirstnameFor(String firstname, String lastname);
}
```
> **Note:** Bulk `@Modifying` queries bypass the JPA first-level cache (persistence context). Use `@Modifying(clearAutomatically = true)` if the persistence context holds managed entities that might become stale.

#### 4. Native SQL Queries
Use `nativeQuery = true` only when database-specific SQL features are strictly required (reduces database portability):
```java
@Query(value = "SELECT * FROM users WHERE email = :email", nativeQuery = true)
Optional<User> findByEmailNative(@Param("email") String email);
```

---

## 4. Transactions & Exception Translation Summary

* **Default Transaction Behavior:** `SimpleJpaRepository` applies `@Transactional(readOnly = true)` at the class level for read performance optimizations, and `@Transactional` on state-changing methods (`save`, `delete`).
* **Service-Layer Transactions:** Always define `@Transactional` boundaries at the **Service layer** so multiple repository calls execute within a single atomic unit of work.
* **Custom Derived Deletes:** Derived `deleteBy...` methods execute a `SELECT` followed by `DELETE` for each entity and require an active `@Transactional` context.
