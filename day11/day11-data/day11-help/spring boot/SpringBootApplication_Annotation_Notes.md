# `@SpringBootApplication` Annotation Study Notes

## 1. What is `@SpringBootApplication`?

- **Placement:** Added to the main entry-point class of a Spring Boot application so it can run as a standalone **JAR** or **WAR**.
- **Composite Annotation:** Combines three core Spring and Spring Boot annotations into a single convenient annotation:

```text
@SpringBootApplication = @SpringBootConfiguration (@Configuration)
                       + @EnableAutoConfiguration
                       + @ComponentScan
```

### 1.1 `@SpringBootConfiguration` / `@Configuration`
- Designates the main class as a Java-based Spring configuration class.
- In addition to beans discovered through component scanning, you can define additional Spring-managed beans inside this class using `@Bean`-annotated methods—the return values of those methods are registered as beans in the Spring container.

### 1.2 `@EnableAutoConfiguration`
- Activates Spring Boot's **auto-configuration** mechanism.
- Automatically creates and configures Spring beans based on the JAR dependencies detected on the classpath (for example, auto-configuring `DispatcherServlet`, `HandlerMapping`, and `ViewResolver` when `spring-webmvc` is present on the classpath—note that Spring Boot configures web MVC automatically without requiring you to add `@EnableWebMvc` manually, as adding `@EnableWebMvc` explicitly actually overrides Spring Boot's default web auto-configuration).

### 1.3 `@ComponentScan`
- Instructs Spring Boot to scan the **current package and all its sub-packages** for classes annotated with stereotype annotations (`@Component`, `@Configuration`, `@Service`, `@Repository`, `@Controller`, `@RestController`, etc.) and register them as Spring beans.
- Treats the main class's package as the **root package** for component scanning.

---

## 2. How to Use `@SpringBootApplication`

To run a Spring Boot application, create a main class annotated with `@SpringBootApplication` and invoke `SpringApplication.run(...)` inside `main(String[] args)`.

### Example (`Main.java`)

```java
package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
```

### What `SpringApplication.run(Main.class, args)` Does
1. Starts the Spring ApplicationContext (IoC container).
2. Scans the root package (`com.app`) and sub-packages (`com.app.controller`, `com.app.service`, `com.app.dao`, etc.) to load Spring beans.
3. Applies auto-configuration based on classpath dependencies and `application.properties` / `application.yml`.
4. Launches the embedded web server (such as **Tomcat**) so the application runs as a standalone app.

### Recommended Package Structure

Place the `@SpringBootApplication` main class in the **root package** above all feature/layer packages so `@ComponentScan` automatically detects every bean:

```text
com.app                          <-- Main.java (@SpringBootApplication)
 ├── controller                  <-- @Controller / @RestController
 ├── service                     <-- @Service
 ├── dao / repository            <-- @Repository
 └── entities                    <-- @Entity
```
