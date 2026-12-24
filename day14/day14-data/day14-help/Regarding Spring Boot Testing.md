Spring boot allows easy integration with  testing frameworks : JUnit 6(Jupiter) and Mockito.
 
Regarding Spring Boot Unit Testing (Data Layer)

Spring Boot provides the @DataJpaTest - class level annotation to test the persistence layer components.

It scans the @Entity classes and Spring Data JPA repositories.

Sets the spring.jpa.show-sql property to true and enable the SQL queries logging.

By Default, JPA test data are transactional and roll back at the end of each test(@Rollback(true)) it means we do not need to clean up saved or modified table data after each test.

Replace the application data source, run and configure the embedded database (in memory eg : H2 | HSQL) on run time classpath(build path)


By default they will autoconfigure in-memory embedded database for testing purposes.
eg H2 database | HSQL

But if you don't want to replace your original database by test database ,use
@AutoConfigureTestDatabase(replace = Replace.NONE)

Since test cases should not modify the state of DB , by default rollback is applied after the execution of test cases.

But , since we wanted to write test cases to insert the recs in emps table , marked 
@Rollback(false)

@DataJpaTest annotation doesn’t load other Spring beans (@Components, @Controller, @Service, and annotated beans) into ApplicationContext(SC) 

By default, it scans for @Entity classes and configures Spring Data JPA repositories annotated with @Repository annotation.

To declare any method as the test case , 
use JUnit annotation - @Test - method level annotation.


2. Spring Boot provides 
2.1 @SpringBootTest for integration testing
(eg : service +dao + DB)
- By Default @Transactional is added over the test case.
- in case of no RuntimeException - tx is committed 
 - otherwise rolled back.

2.2 Use @WebMvc 
 - for testing of MVC controllers & RestControllers (in a standalone manner , w/o using the actual service layer)
 - Service layer can be mocked using @MockBean annotation


2.3 Use TestRestTemplate class
  - for controller + service +dao + DB
  - @SpringBootTest
 -  end - to -end testing
- Simply inject the dependency , in test class
Eg. @Autowired
      private TestRestTemplate testTemplate;
Use API - getForEntity(GET), postForEntity(POST)...

for GET | POST | PUT....

It's deprecated in Spring Boot 4.x 
- Replaced by RestTestClient




