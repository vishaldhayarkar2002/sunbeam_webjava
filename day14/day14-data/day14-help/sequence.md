React Integration for Users full stack application
Data Layer Testing 
Advanced REST API
- DTO vs Entity
- JPA annotation @MapsId for further normalization
- Practice End Points (as many as time permits)
-   Candidate sign in
- Get Candidate specific details
-   Get available jobs not yet applied
-   Get applied jobs
-   Apply for job
-   Post new job by company
-   Candidate sign up 
- Server Side Validations
Global(Centralized)  Exception Handling




Solve 
HTTP resp 
SC 200 , Body - User details (received from service layer)
ResponseEntity.ok(user details);

SC 204 no body
ResponseEntity.noContent().build()


SC 400 , error message
ResponseEntity.status(HttpStatus.NOT_FOUND).body("err message");


Revise

 - What is REST ?
- Representational State Transfer
- Transferring the state (state of the resources - Candidate , Profile, Company , Job ,JobApplication , Skill)
- in a machine independent , platform independent , technology independent  manner
- between client & server
- using HTTP protocol

To support technology independence
- instead of transferring the state , representation of state.
- JSON | XML
- lightweight data exchange format : JSON

REST - not a protocol
- architectural standard followed by the developer teams to create a full stack application.
- Specifies certain rules(constraints) 
- Most important : stateless (DO NOT maintain the state of the client in backend using HttpSession)

REST revolves around
- nouns : resources
- verbs : HTTP Methods
GET , POST , PUT , PATCH , DELETE
- Response must contain valid response status code
SC 200 - OK
SC 201 - Created
SC 204 - No Content
SC 400 - Bad request
SC 401 - Authentication Failure (UNAUTHORIZED)
SC 403 - Access Denied (Forbidden)
SC 404 - Not Found
SC 409 - Conflict
SC 500 - Server internal error


Revise Annotations
  - @ResponseBody
 - @RestController
 - @RequestBody
 - @RequestParam
 - @PathVariable
 - @CrossOrigin

 - Enter Advanced REST 
  - Add Swagger dependency for testing REST API
  (SpringDoc OpenAPI Starter)

Start with 
- backend of Job Portal full stack application.
 - ResponseEntity
 - ApiResponse DTO

 - Entity Associations along with REST APIs
 - Entity vs DTO separation  & ModelMapper
 - Validations (server side)
 - Global Exception handling


Refer to Project Tips

1. Instead of sending a response body (Eg. List<User>) from the REST controller
-Better practice 
- wrap this response body within entire response packet , along with status code and response headers (optionally)
- Refer to Project Tips.md for details

 Here onwards what will be return type of RestController methods?
ResponseEntity<?>
? - can be substituted by any java type

2.
Instead of returning a String from backend (which is difficult to parse at front end)
- return JSON representation of Api Response  class | record
Typical Fields
- TimeStamp (date & time)
- status : Success | Failed
- Message : detailed message

3. Entity vs DTO
-DTO separates API contract from database design.
-Refer to Project Tips.md

4. @MapsId  
- JPA annotation for shared PK 
@MapsId 
- Do not generate a separate primary key for Candidate.
- Use the associated LoginDetails primary key as Candidate's primary key.(i.e shared PK)
- The same applies to Company.
In other words, the parent entity's primary key becomes the child entity's primary key as well as its foreign key.

 @MapsId does not automatically create the LoginDetails record or generate the ID itself. It maps the shared identity. You still need to persist the associated LoginDetails OR use cascading.



1. Sign In
Who - Candidate | Company (recruiter) | Admin
UI - common login form

URL - http://host:port/users/signin
Method - POST  
Eg . Candidate | Company | Admin Logs in 
Payload - email , password  (Auth Request DTO)
Success Resp -SC 200   Auth Resp DTO (user id ,name, email , role , message)
Failure Resp - SC 401 ApiResp DTO(status : failure , timestamp , message)

Dev Steps
1. UserController
2. UserService
3. LoginDetailsRepo
4. LoginDetails
5. login_details
6. DTOs - req , resp DTO
7. custom exception




User Authentication flow visualization
User logs in 
 -> successful -> front end gets AuthResp DTO containing role
Front end saves it  sessionstorage

In case of candidate login (ROLE_CANDIDATE)
Front end (react) navigates it to Candidate Dashboard
Solve
1. Get candidate details 
I/p - candidate id (using path variable)
Response 
including 
- phone
- total experience in years 
- DoB
- linked in URL

2. Find Available Jobs , that candidate has not yet applied to 
I/p - candidate id (using path variable)
Response - List of available Jobs DTO containing 
 - job type , salary	, required experience in years , company name
Eg. 
JobApplicationRepo 
@Query("""
  select new com.jobportal.dtos.JobDTO(j.jobType,j.salary,j.requiredExperienceInYears,
c.companyName) from Job j join j.myCompany c 
  where j.status=:sts and j.id not exists (select ja.appliedJob.id from JobApplication ja where ja.applicant.id=:cid)
""")
List<JobDTO> getAvailableJobs(Long candidateId);


Server side Validations
- Presentation Logic validations
Eg - email required , password strong must be supplied ,end date > start date...
- Detected in Rest Controller
- validation failure
Dev Steps for validating request body
1.  add validation annotations in request DTO
(Jakarta.validations -> implemented by Hibernate validator)
Eg. @NotNull - non string & required field
@NotEmpty - collection | string
@NotBlank - string not containing white spaces
@Email - valid email format
@Pattern(regex="...")
@Past , @Future , @Positive 

2. Add @Valid annotation along with @RequestBody


After adding above annotations
- SC detects validation failure
- It throws - MethodArgumentNotValidException
- Sends Error Response Object(JSON)
 - TS , status , message , 
+ 
Complete stack trace - UNDESIRABLE

Solution 
- Global exception handling

- B.L Validations
Eg. Same candidate can't apply for the same job again (dup)
 During signup (candidate | company) - can't use duplicate email | phone no
- Service layer
Eg. existsByEmail - LoginDetailsRepo
    existsByPhone - CandidateRepo



Spring Data JPA practice
 
1.  Count no of products in specified category name
   
2.  
List<User> findTop10ByLastnameOrderBySubscriptionAmountDesc(String lastName)
Rets List of users 
- top 10
- matching by lastName
- desc ordered by subscription amount 

3 
List<User> findByEmailContainingAndRole(String searchKey, UserRole role);
Equivalent JPQL - SELECT u FROM User u
WHERE u.email LIKE %:searchKey%
  AND u.role = :role

4.
Some more examples
deleteById, deleteByEmail ,deleteByRole - valid 
findByLastNameContaining - valid (like %last_name %)
existsByPhone - valid
countByStatus   - valid

updateBy - INVALID derived query !

Instead either  use 
For bulk updates - 
@Modifying @Query ("update User u set u.regAmount=u.regAmount -(u.regAmount*:percentage/100) where u.role=:role")
int applyDiscount(@Param("percentage") int percentage, @Param("role") UserRole role);

OR for single updation 
select + update 



















