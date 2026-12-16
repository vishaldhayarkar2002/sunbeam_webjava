# Apache Maven — Study Guide

**Apache Maven** is a popular Java project management and build automation tool maintained by the Apache Software Foundation. It can be used via the `mvn` command-line utility on any OS and has built-in support in modern Java IDEs (such as the **m2e** plugin in Eclipse / Spring Tool Suite).

---

## 1. Core Responsibilities of Maven
* **Dependency Management:** Downloads required third-party `.jar` files from Central or Remote repositories into a local repository and adds them to the project `CLASSPATH`.
* **Compilation:** Compiles Java source code.
* **Testing:** Executes unit test cases.
* **Packaging:** Packages compiled code and resources into distributable formats (`JAR` or `WAR`).
* **Installation & Deployment:** Installs artifacts into the local repository for reuse across local projects or deploys them to a remote repository for team/organization sharing.

---

## 2. Build Tool Comparison (Java vs. Node.js)

| Feature / Concept | Java (Apache Maven) | Java (Gradle) | Node.js (`npm` / `yarn`) |
| :--- | :--- | :--- | :--- |
| **Configuration File** | `pom.xml` | `build.gradle` / `build.gradle.kts` | `package.json` |
| **Install / Build Commands** | `mvn clean compile`, `mvn install` | `gradle build` | `npm install`, `npm start` |
| **Dependency Storage** | Local `.m2` repo (linked in IDE as *Maven Dependencies*) | `~/.gradle/caches` | `node_modules/` |

---

## 3. Standard Directory Layout
Maven enforces a convention-over-configuration folder structure:

```text
project-root/
├── pom.xml                  # Project Object Model (heart of Maven)
└── src/
    ├── main/
    │   ├── java/            # Application Java source classes
    │   └── resources/       # Application configuration files (e.g., application.properties, hibernate.cfg.xml)
    └── test/
        ├── java/            # Unit & integration test classes
        └── resources/       # Configuration files for tests
```

---

## 4. Maven Repositories

| Repository Type | Location / Host | Purpose |
| :--- | :--- | :--- |
| **Local Repository** | **macOS / Linux:** `~/.m2` (`/Users/<user>/.m2` or `/home/<user>/.m2`)<br>**Windows:** `C:\Users\<user>\.m2` | Caches all downloaded dependencies on your machine and supplies JARs to the project `CLASSPATH`. |
| **Central Repository** | Hosted by Maven community (`https://mvnrepository.com/repos/central`) | Public repository hosting standard open-source JARs published by vendors. Used automatically if a JAR is missing locally. |
| **Remote Repository** | Hosted on an internal/private web server | Stores organization-specific or proprietary dependencies. Configured in `pom.xml` or `settings.xml`. |

---

## 5. `pom.xml` (Project Object Model)
Located at the root of the project, `pom.xml` is the core configuration file holding all build and dependency metadata:

* **Dependencies:** Third-party JARs required by the project, uniquely identified by their **Maven Coordinates**:
  * `groupId` — Organization or project group (e.g., `org.springframework.boot`)
  * `artifactId` — Specific library/module name (e.g., `spring-boot-starter-web`)
  * `version` — Release version (e.g., `4.0.0`)
* **Build Plugins:** Custom actions and framework integrations executed during the build lifecycle (e.g., compiler plugin, Spring Boot Maven plugin).
* **Profiles:** Environment-specific build configurations (e.g., `dev`, `qa`, `test`, `prod`) that alter properties, dependencies, or build steps per target environment.

### Parent POM & Effective POM
* **Parent POM (`<parent>`):** Allows a child `pom.xml` to inherit properties, dependency versions, and plugin configurations from a parent POM (such as `spring-boot-starter-parent`). Child POMs can override inherited settings or add new ones.
* **Effective POM:** The final, resolved XML configuration produced after merging the project's `pom.xml` with its Parent POM and Maven's Super POM.

---

## 6. Maven Build Lifecycles, Phases & Goals

Maven organizes builds into **Build Lifecycles**, each composed of sequential **Build Phases** executed via **Goals** (e.g., `mvn clean install`).

### Core Lifecycles
* **`clean` Lifecycle:** Deletes all previously generated build artifacts (`target/` directory).
* **`default` Lifecycle:** Handles validation, compilation, testing, packaging, installation, and deployment.

### Sequential Phases in the `default` Lifecycle

| Phase | Description |
| :--- | :--- |
| **1. `validate`** | Validates project structure and `pom.xml` syntax; downloads missing dependencies into the local `.m2` repository. |
| **2. `compile`** | Compiles the application's source code (`src/main/java`) into `.class` bytecode under `target/classes`. |
| **3. `test`** | Runs unit tests (`src/test/java`) against compiled code using a testing framework (e.g., JUnit). |
| **4. `package`** | Bundles compiled code and resources into a distributable archive (`JAR` or `WAR`). |
| **5. `install`** | Copies the packaged `JAR`/`WAR` into the local `.m2` repository so other local projects can depend on it. |
| **6. `deploy`** | Uploads the final package to a remote repository for sharing across teams and environments. |

---

## Reference
* [Jenkov Maven Tutorial](http://tutorials.jenkov.com/maven/maven-tutorial.htm)
