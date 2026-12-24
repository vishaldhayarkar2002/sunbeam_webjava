Project Tips (Standard design practices for back end)
1.Instead of sending plain strings(error or succes messages) to the front end, create a API respose object(DTO -data transfer object - either using a record | java class with lombok annotations) and send it to the client
Typical fields 
- Time Stamp
- message
- status - sucess |failure

2. DO NOT directly send data in response body ,
-  instead wrap it in ResponseEntity object, which represents ENTIRE HTTP response(status code,header/s, body)
How ?
Use o.s.http.ResponseEntity<T> -generic class
T - type of body content
- ResponseEntity class 
 -  represents ENTIRE HTTP response .
API
Either using a constructor 
OR
Using Builder (method chaining) pattern
 - used more often
1. To add only status code & build the response packet
ResponseEntity.status(HttpStatusCode code).build() : ResponseEntity

HttpStatusCode - interface
implemented by enum - HttpStatus 
-Supports all status codes (1XX ....5XX)

Eg . ResponseEntity.status(HttpStatus.NO_CONTENT).build();
ResponseEntity.ok();
ResponseEntity.notFound();

2. To customize status code & body content
Eg. ResponseEntity.status(HttpStatusCode code).body(T body);


3. Spring recommendation for D.I
-	Use constructor based D.I instead of field level D.I
Why 
- Supports dependency first & then dependent appraoch - valid 
- Can support immutable state in singleton spring beans (via final fields)
 - to ensure inherent thread safety
- Instead of explicitly adding a constructor , simply add
@RequiredArgsConstructor -
 It generates a parameterized ctor including final & not null fields(@NotNull)

4. Use case - Auth Request payload & Auth resp .
IMPORTANT Design Tip in developing backend of Full Stack Application
- Separate DB design from the API Contract 
- Do not  expose entities directly to the REST client.
Typically use Entities - only DAO layer <--> DB
Service , Controller & REST Client - use DTOs

Why DTO is standard pattern ?
If you expose your JPA Entity directly in controller responses or input payloads:
 -  internal database structure  , along with the associations , is exposed
Eg. Job *<---->1 Company fields, passwords, internal IDs, flags, status enums…
These are internal, not API-safe.
- Risks breaking the frontend when the DB design changes
Add a column -> entity changes -> all JSON responses change -> frontend breaks.
- You accidentally accept unwanted fields from user input
Eg : user sends "role": "ADMIN" — bad practice.
Entities do not protect you.
- You might load nested relationships accidentally (select N+1 issue) OR you might get LazyInitializationException

Returning entity brings all eager relationships -> results into  huge JSON response -> system slows down.

DTO separates API contract from database design.

Separation of Entity and DTOs
Entity - DB table
DTO(Data transfer object) - customized view

4.1 REST client sends payload (JSON | XML)
- @RequestBody - DTO (request DTO)
- In RestController 
 - De serialization (JSON -> Java - DTO)
 -Jackson invokes setters on the DTO (during de-serial)

4.2 RestController -> DTO -> Service

4.3 Service Layer has to convert (map)
DTO -> Entity (getters on DTO & setters on Entity)

4.4 Service layer invokes DAO's method 
- passing entity

4.5 DAO layer fires the query(Eg . empDao.save(empEntity) -> persistent entity)

4.6 DAO layer returns entity/Collection of entities to Service layer

4.7 Service layer converts
Entity ->  DTO (getters of entity & setters of DTO)

sends it to RestController

4.8 RestController sends @ResponseBody DTO/Collction of DTO 
-> JSON (serialization)
During serialization - getters of DTO & sets data in JSON
 - Jackson

4.9 JSON representation  of DTO/s will be sent to REST client.


5. Instead of doing these conversions (Entity <----> DTO) manually , use 3rd party libraries
Vendors - ModelMapper , MapStruct or Jackson


Steps in configuring ModelMapper class as spring bean
0. Add the ModelMapper 's dependency in pom.xml.
1. Create a java configuration class or add it directly in the main class
@Configuration - class level annotation(equivalent to xml based bean config ) or 
@SpringBootApplication

Good news - Spring boot app class(main class - starting point of Spring boot app) is already implicitly annotated with @Configuration , so that no separate config class is required.

2. Add @Bean annotated method (equivalent to <bean> tag)
- to register 3rd party (Eg - ModelMapper) class as a spring bean.
- so that SC manages its life cycle. 
- it is  available as dependency in other spring beans.
- Create ModelMapper object & configure
- set Property Condition 
 - not null
- set matching strategy
 - strict

3. Inject ModelMapper bean as dependency in the service layer
- using ctor based D.I

4. Use ModelMapper API
public D map(Object src , Class<D> destinationClass)
Maps source object to an instance of destinationType. 
D -  destination type
Returns:
fully mapped instance of destinationType

Limitation
- ModelMapper can't perform serialization / de-serialization of recirds directly.
So use JsonMapper class - along with records for these conversions


5. JPA Tip
Never create uni directional one-->many association
(since it involves additional queries to DB)
Recommendation
5.1 Bi  dir one <-----> many 
- harder to configure.
5.2 Uni dir many ---> one (efficient , easier to configure)
Eg - Appointment *----->1 Doctor | Patient
5.3 Uni dir 
one - one
5.4 Uni dir
many -many
In 5.3 & 5.4 - can always replace by a bi dir association



6. Never add CascadeType.REMOVE(ALL) in many-many association
- otherwise un necessary data from the parent tables will be deleted .

7. To configure  a typical one <---->  many , bi dir association, use
Eg. //Department 1--->* Employee
@OneToMany(mappedBy = "myDepartment",cascade =CascadeType.ALL,
orphanRemoval = true)
private List<Employee> employees=new ArrayList<>();

In Employee class (as usual)
//Employee  *------>1 Department
@ManyToOne
@JoinColumn(name="dept_id",nullable = false)	
private Department myDepartment;

8. In the project  if  you need to start 
entity ids from some start value onwards in auto increment manner

Simplest tip 
After table generation 
alter table users AUTO_INCREMENT=100;
- It will start generating the ids from 100 onwards
OR 
Use ID generation strategy as sequence or Table.

















