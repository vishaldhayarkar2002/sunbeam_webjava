Any Questions ?????
Recap the flow 
Identify the problems & enter Spring boot


Dev Steps 
1. Create Spring Boot Application
- Spring Starter Tool (STS)
- web , thyme leaf , spring data JPA, validation , Lombok , dev tools
2. To run spring boot app
R click on the project -> Run As -> Spring Boot App
- failed - since DB configuration is missing !

3. To configure
- <resources> 
 - application.properties | application.yml
- Add Datasource properties 
 - JDBC Driver , DB URL , user name & password.

4. Port existing web app (users) on Spring boot.
- Copy controller , service , DAO & entities

5. Instead of using legacy JSP technology for view layer
- Replace it by Server side modern Template engine - Thymeleaf
Steps
5.1 Add Spring boot thyme leaf starter in pom.xml
5.2 Spring boot automatically configures ThymeleafViewResolver
5.3 Default prefix
- src/main/resources/templates
Default Suffix - .html

5.4 In this HTML
- add XML name space - www.thyleaf.org (with prefix of th)
- Then all thyme leaf tags can be directly used in .html page

6. Continue with 
- List of users

7. Problem while getting list of users
- White label error page (spring boot generated error page)
-Root cause 
- Spring throws exception : No Current Session Context configured!!!!
- Error is in the DAO layer - at sessionFactory.getCurrentSession() 
Cause - Spring boot doesn't give a direct access to hibernate native APIs(org.hibernate-
Session , SessionFactory)

Solution - Replace Hibernate by its abstraction 
- JPA (specification)
In DAO layer 
- Replace SessionFactory dependency by
 - jakarata.persistence.EntityManager (super interface of Session)
Eg.
In DAO layer
@Autowired
Private EntityManager manager;

OR
@PersistenceContext //JPA
Private EntityManager manager;


8. Project Tip

Replace Field Level D.I 
By
Constructor based D.I
Since
- dependency first & then dependent .
- Can add final fields -> immutable state-> inherent thread safety
- Simply add @RequredArgsConstructor (Lombok annotation)
 - to auto generate a parameterized constructor  with final & non null fields

9. Enter Spring Data
- Yet another framework from Spring Eco System
To reduce boilerplate CRUD operations from DAO layer
Developer needs to write only interfaces (specs) & Spring Data offers readymade standard implementation.
Offers
- Spring Data JDBC
- Spring Data JPA
 It supplies ready made standard implementation of JPA's EntityManager API

Spring Data JPA (API)
Repository<T,ID> 
- extended by CrudRepository , PagingAndSortingRepository
 - CrudRepository extended by ListCrudRepository 
 - PagingAndSortingRepository extended by ListPagingAndSortingRepository

JpaRepository<T,ID> extends ListCrudRepository, ListPagingAndSortingRepository

T - Data Type entity
ID - Data Type ID property


JpaRepository implemented by SimpleJpaRepository<T,ID>
 - annotated with @Repository + @Transactional(readOnly=true)

Our DAO interfaces simply extend from JpaRepository<T,ID>
Eg - public interface CandidateRepository extends JpaRepository<Candidate,Long>
{}

Spring Data JPA offers supports at 3 different levels

1. Inherited API
1. public List<T> findAll()
- Returns all entities. 
Eg . count , findById, existsById, findAll.....

OR 

2. Derived Queries
- Use pre defined method name patterns & SDF (Spring Data Framework) will automatically generate the implementation (till Spring Boot 3.x - @ run time via Java Reflection , Spring 4.x onwards  , it uses AOT - ahead of time tools to generate the JPQL at build time itself)

- findBy | getBy
- deleteBy
- existBy
- countBy

Eg. To get list of available users (LoginDetailsRepo)
List<User> findByStatusTrue();

OR
3. Custom Queries


Dev Steps Continued
Objective 
- delete user details (soft delete)

After clicking on Delete
-> http://localhost:8080/users/delete/5

Dev Steps

1. DAO (Repository Layer)
- findById -> Optional<LoginDetails> 

2. Service Layer

3. Handler (Controller)




Important java.util.Optional<T>  methods
- public T orElseThrow(Supplier<? extends Throwable> exceptionSupplier)
 - Returns data (T) in case of non empty Optional
 - Otherwise throws exception specified by Supplier

Eg. 
LoginDetails details=loginDetailsRepo.findById(userId) //Optional<LoginDetails>
			.orElseThrow(() -> new ResourceNotFoundException("user id invalid!!!!"));

4. How to bind incoming URI (path variable) variable to method argument ?
@PathVariable 
- method arg level annotation

5. How to bind incoming Query parameter to method argument ?
@RequestParam
- method arg level annotation






































