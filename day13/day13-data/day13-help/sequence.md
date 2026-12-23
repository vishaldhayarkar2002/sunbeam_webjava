
1. Revise and understand Spring Data JPA 
- API & Methods
Refer 
Study Material - Spring Data JPA Guide 
day12_help\Spring Data Examples.md



Spring Data JPA
- If the requirement can't be solved using either inherited APIs or Derived Queries
 Use Custom Queries (added in the interface)
Steps
1. Add @Quqry("JPQL") - select
   int | long | void | Optional | List | Set anyMethodName(@Param ("paramName")....)
- @Param - injecting named IN parameters

2. DML
  @Quqry("DML JPQL")
    @Modifying
   int | long | void anyMethodName(@Param ("paramName")....)
- @Param - injecting named IN parameters

3. To add native (SQL) query
Add @Quqry(value="SQL",nativeQuery=true)
Method Declaration	





1.5 Solve 
Get all companies by specific location
CompanyRepository extends JpaRepository<Company,Long>
{
  List<Company> findByLocation(String location1);
}



Find all jobs posted after specific date
JobRepo extends JpaRepository<Job,Long>
List<Job> findByCreatedOnAfter(LocalDate date);


Get jobs containing specific keyword in its description
JobRepo extends JpaRepository<Job,Long>
List<Job> findByDescriptionContaining(String keyword);


Get skills for specific job id
JobRepo extends JpaRepository<Job,Long>
JobServiceImpl
1. findById(jobId) -> Optional -> orElseThrow -> Job :Persistent -> job.getSkills().size()
OR
2. @Query("select j from Job j join fetch j.skills where j.id=:jid")
Optional<Job> fetchJobDetails(@Param("jid") Long jobId);

OR

3
For lifting only skills
- JobRepo
2. @Query("select s from Job j join j.skills s where j.id=:jid")
List<Skill> fetchJobDetails(@Param("jid") Long jobId);


Get jobs posted for specific skill name
Given - Job has-a Set<Skill> skills
Skill has-a skillName

JobRepo

 @Query("select j from Job j join j.skills s where s.skillName=:name")
List<Job> fetchJobsBySkillName(@Param("name") String (skillName1)




Get jobs posted by specific company name after specific date

Update salary of full time jobs posted by some company by id
JobRepo
Given in Job class
1. @ManyToOne //mandatory
	@JoinColumn(name="company_id",nullable = false)
	private Company myCompany;

2. private JobType jobType;
JobRepo
@Query("update Job j set j.salary=:new_sal where j.jobType=:job_type and j.myCompany.id=:cid")
@Modifying
int updateSalaryForFullTimeJobs(@Param("cid") Long companyId, @Param("job_type") JobType type,@Param("new_sal") int salary ); 


Update salary of full time jobs posted by some company by company name
.....

Delete all job applications created after specific date
JobApplication - createdOn
JobApplicationRepo 
int  deleteByCreatedOnAfter(LocalDate date);


Get all products (name , price)
Steps
- DTO - projection
Name, price (record)
Package com.ecommerce.dtos;
public record ProductDetails(String name, double price) {}


In productRepo
@Query("select new com.ecommerce.dtos.ProductDetails(p.productName,p.productPrice) from Product p")
List<ProductDetails> getSelectectProductDetails();












Delete user by id , who is not admin

Find all applied jobs by specific candidate is


2. Assignment status

3. Revise   the flow of delete user
 - with redirect

4. Discuss Add User.
4.1 Render form phase
-> Client clicks on "Add User Link"
-> /users/add -> D.S -> H.M -> D.S
-> Add a new method in UserController
Simply add LoginDetails(entity- model) in the model attribute map
-> forward -> add.html


New Annotation
@ModelAttribute - annotation can be either added on method argument level , for data binding
OR
Can be also added on the return type.
Eg. @ModelAttribute("user_details") LoginDetails details)
SC creates the model & populates it by loading the request data.
For data binding from view -> model





















Enter REST
- Concept , Annotations & Implementation

 - refer to "REST\Spring Boot REST Steps.txt"


Important Spring annotations (in developing backend application using REST APIs)
1. @RestController
 - class level annotation
 - Consists of 
  = @Controller - at the class level
      +
    @ResponseBody - added implicitly on return types of all request handling methods

 2. request handling methods
 - @GetMapping - GET - to get a resource from the server
 - @PostMapping - POST - to create a resource on the server - 
 - @PutMapping - PUT - for complete update the resource
 - @PatchMapping - PATCH - for partial update the resource
 - @DeleteMapping - DELETE - to delete a resource

3. @ResponseBody
 - Added implicitly on return type of request handling method , in rest controller
 - performs Serialization (marshalling)
  - Java -> JSON | XML conversion
 Spring supplies an interface
 - o.s.http.converter.HttpMessageConverter
  for these conversions.
Spring boot chooses a default vendor as Jackson , 
- for actually performing these conversions.
 - It's auto-added along with Spring boot web starter.
Other popular vendor - Gson (google)

4. @RequestBody
  - must be added explicitly on the method argument of the
    request handling method.
  Use case - POST , PUT , PATCH
  - performs De Serialization (un marshalling)
  -  JSON | XML -> Java conversion

5. @RequestParam
 - to bind incoming request(query) parameter to method argument
 - appears on the method argument of request handling method
Use case - filtering conditions , page size , page no etc.
Eg. List all the products from specific category name
URL - http://host:port/products/category?name=shoes


6. @PathVariable 
 - to bind incoming URI template  variable to method argument
 - appears on the method argument
Use case - typically for resource id(which is mandatory for the REST API call)
Eg. On Candidate's dashboard , to display candidate's details
URL - http://host:port/candidates/10
Use a template - {candidateId} - can be replaced by any candidate's  id


7. @CrossOrigin(origins="http://localhost:3000")
  - method level | class level annotation
  - To enable CORS header in the response , so that browser can start accepting the 
response from the backend application.









