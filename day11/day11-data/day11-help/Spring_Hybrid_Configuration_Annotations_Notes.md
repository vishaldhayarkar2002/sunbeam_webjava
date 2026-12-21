# Spring Hybrid Configuration & Annotations Study Notes

## 1. Hybrid Configuration Approach

The **Hybrid Approach** combines minimal XML configuration with stereotype and dependency-injection annotations (`reduced XML + reduced Java boilerplate + majority annotations`).

### Setup Steps in XML (`applicationContext.xml`)

1. **Remove Explicit `<bean>` Definitions:** Delete individual `<bean>` tags from the XML configuration file.
2. **Add `beans` and `context` XML Namespaces:**

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="
           http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd
           http://www.springframework.org/schema/context http://www.springframework.org/schema/context/spring-context.xsd">

    <!-- Enables internal bean annotations (@Autowired, @PostConstruct, @PreDestroy, etc.) -->
    <context:annotation-config />

    <!-- Scans specified base packages (and sub-packages) for Spring stereotype annotations -->
    <context:component-scan base-package="com.app.controller, com.app.service, com.app.dao" />

</beans>
```

3. **How `<context:annotation-config />` and `<context:component-scan />` Work:**
   - `<context:annotation-config />`: Instructs the Spring Container (SC) to activate internal annotations such as `@Autowired`, `@PostConstruct`, and `@PreDestroy` on registered beans.
   - `<context:component-scan base-package="..." />`: Instructs the SC to scan the comma-separated base packages (including all sub-packages) for classes annotated with stereotype annotations (`@Component`, `@Service`, `@Repository`, `@Controller`, `@RestController`, `@ControllerAdvice`, etc.) and register them as Spring-managed beans. *(Note: `<context:component-scan>` implicitly enables `<context:annotation-config>` as well.)*

---

## 2. Stereotype Annotations (Class-Level)

Stereotype annotations mark classes so the Spring Container detects them during component scanning and manages their life cycle.

| Annotation | Role / Layer | Equivalent XML & Bean ID Rules |
| :--- | :--- | :--- |
| **`@Component`** | Generic Spring-managed bean (super-type without layer-specific semantics) | `@Component("abc")` → `<bean id="abc" class="beans.MyBean"/>`<br>`@Component` → `<bean id="myBean" class="beans.MyBean"/>` (default camelCase class name) |
| **`@Controller`** | Presentation / Web MVC request-handling controller bean | Sub-type of `@Component` |
| **`@Service`** | Service layer (Business Logic) bean | Sub-type of `@Component` |
| **`@Repository`** | Persistence / DAO layer bean (also enables automatic persistence exception translation) | Sub-type of `@Component` |
| **`@RestController`** | RESTful web service controller (`@Controller` + `@ResponseBody`) | Sub-type of `@Component` |
| **`@ControllerAdvice`** | Global exception handler across all MVC `@Controller` beans | Specialization of `@Component` |
| **`@RestControllerAdvice`** | Global exception handler across all `@RestController` beans | `@ControllerAdvice` + `@ResponseBody` |

---

## 3. Bean Scope, Lazy Initialization & Life Cycle Annotations

| Annotation | Level | XML Equivalent | Description |
| :--- | :--- | :--- | :--- |
| **`@Scope("singleton \| prototype \| request \| session")`** | Class | `scope="..."` | Defines the bean's scope (default is `singleton`). |
| **`@Lazy(true \| false)`** | Class / Method | `lazy-init="..."` | Defers singleton bean instantiation until it is first requested. |
| **`@PostConstruct`** | Method | `init-method="..."` | Executes initialization logic after dependency injection completes (`jakarta.annotation.PostConstruct`). |
| **`@PreDestroy`** | Method | `destroy-method="..."` | Executes cleanup logic before the container destroys a singleton bean (`jakarta.annotation.PreDestroy`). |

---

## 4. Dependency Injection (DI) Annotations

### 4.1 `@Required` (Legacy — Deprecated in Spring 5.1+)
- **Target:** Setter method.
- **Purpose:** Previously indicated whether a property dependency was mandatory (`true` by default) or optional (`false`). Modern Spring applications use **constructor injection** or `@Autowired(required = true)` instead.

### 4.2 `@Autowired` (Autowiring `byType`)
- **Target:** Constructor (recommended), setter method, arbitrary config method, or field.
- **Default Behavior:** `required = true` (mandatory dependency resolved **by type**).
- **Field-Level Example:**

```java
// Dependency implementation
@Component
public class TestTransport implements Transport {
    // ...
}

// Dependent bean
@Component
public class ATMImpl {

    @Autowired(required = true) // Autowires byType; no setter, constructor, or XML <bean> needed
    private Transport myTransport;
}
```

- **Resolution Outcomes:**
  - **1 Match Found:** Spring Container injects the matching bean cleanly.
  - **0 Matches Found:** Throws `NoSuchBeanDefinitionException` (wrapped in `UnsatisfiedDependencyException`) when `required = true`.
  - **Multiple Matches Found:** Throws `NoUniqueBeanDefinitionException` due to ambiguity.

### 4.3 `@Autowired` + `@Qualifier` (Resolving Ambiguity `byName` / Bean ID)
- **Target:** Field, constructor parameter, or method parameter.
- **Purpose:** Disambiguates multiple beans of the same type by specifying the exact target bean ID.

```java
@Component
public class ATMImpl {

    @Autowired
    @Qualifier("testTransport") // Searches for a bean with id="testTransport"
    private Transport myTransport;
}
```

- **Resolution Outcomes:**
  - **Single Match Found:** Field-level DI succeeds without exceptions.
  - **Match Not Found:** Throws `UnsatisfiedDependencyException` / `NoSuchBeanDefinitionException`.
  - **Multiple Matches Found:** Throws `NoUniqueBeanDefinitionException`.

### 4.4 `@Resource` (Standard J2EE / Jakarta Annotation — Autowiring `byName`)
- **Package:** `jakarta.annotation.Resource` (formerly `javax.annotation.Resource`).
- **Behavior:** Resolves dependencies **by name** (`name = "dependencyBeanId"`) first, falling back to `byType` if no name is specified.

```java
@Component
public class ATMImpl {

    @Resource(name = "testTransport") // Autowires byName via field-level DI
    private Transport myTransport;
}
```

---

## 5. Spring Expression Language (SpEL)

- **What is SpEL?** A dynamic expression language introduced in **Spring 3.x** that supports querying and manipulating an object graph at runtime.
- **Syntax:** `#{SpEL expression}` (similar to JSP EL `${...}`).
- **Capabilities:**
  - Calling getters and setters
  - Invoking constructors
  - Calling static and instance methods
  - Accessing bean properties, collections, and logical/arithmetic operators

```java
@Component
public class SampleBean {

    @Value("#{systemProperties['user.region'] ?: 'IN'}")
    private String region;

    @Value("#{T(java.lang.Math).random() * 100.0}")
    private double randomScore;
}
```
