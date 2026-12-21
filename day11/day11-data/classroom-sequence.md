Day 11 Classroom Sequence

1. Revise D.I, Spring Annotations with Steps
2. Spring MVC Concept & Implementation

Dev Steps
1. Create | copy Maven Project to download
- spring core , MVC , Hibernate dependencies
- Force update &n Maven build - clean compile

2. Configure the entry point (centralized dispatcher | global interceptor | router) 
- Readymade implementation of Front Controller Pattern
- Supplied by Spring 
- org.springframework.web.servlet.DispatcherServlet
 - to intercept ANY request coming from any client
-life cycle is managed by WC (web container)

2.1 Add servlet tags in web.xml
- <servlet> & <servlet-mapping>
- Global interceptor url-pattern : /
- load-on-startup : 1 (eager init)

3. D.S (DispatcherServlet) starts the SC(Spring Container) in its init() method
- using hybrid configuration approach
- Defaults 
Name- servletName-servlet.xml (Eg. spring-servlet.xml)
Location - WEB-INF
Contents - xml tags for metadata instructions for SC
(Enable class internal annotations, specify base package for component scan , enable MVC annotations, configured ViewResolver bean)

3.1 ViewResolver - interface implemented by InternalResourceViewResolver
-specific for JSP
- configured as spring bean
- Propeties
1. prefix - /WEB-INF/views/
2. suffix - .jsp
Job of V.R (ViewResolver) 
- Translation from LVN (Logical View Name ) -> AVN (Actual View Name)
AVN = Prefix+LVN+suffix
Eg. LVN : index
AVN - /WEB-INF/views/index.jsp

4. Objetive 
- Understand Spring MVC Flow & render home page(index.jsp)


5. Create request handling controller (prog supplied)
5.1 Add class level annotation
- @Controller - declares a spring bean containing request handling logic (Handler)

5.2 Add request handling method/s
Method level annotations
@RequestMpping - service(rq,rs) - can handle ANY HTTP method
@GetMapping - doGet - can handle  HTTP GET
@PostMapping - doPost - can handle  HTTP POST


5.3 Typically  Return type of Handler method
- String => LVN (logical view name)

6. Objective 
Understand ModelAndView by rendering dynamic contents (LocalDateTime.now())

7. How to send data (results of Business action) from Handler to View Layer ?
- Using Model Attributes
Handler creates model attributes -> sends them to D.S
 -> D.S gets AVN from V.R
-> D.S adds these model attributes under request scope -> forward the client to View Layer


8. What are ways of adding model attributes?
8.1 Using o.s.w.s.ModelAndView - class
-Holder of model attributes + LVN
Constructor
public ModelAndView (String viewName,String modelAttrName,Object modelAttrValue)

Dev Steps
1. Add new Handler - TestController
@Controller 
@RequestMapping("/test") - class level base url pattern

1.1 Add req handling method
@GetMapping("/test1")
Public ModelAndView testModelAndView() {
 Return new ModelAndView(....);
}

OR

8.2 Using o.s.ui.Model - interface 
- Holder of only model attributes  (Map)
Method to add model attributes
public Model addAttribute(String modelAttrName,Object modelAttrValue)
- Better alternative 
- Doesn't mix up view name & model attributes
- Pure IoC based.


Dev Steps
1. Add new Handler - TestController
@Controller 
@RequestMapping("/test") - class level base url pattern

1.1 Add req handling method
@GetMapping("/test2")
Public String testModelMap(Model map) {
 map.addAttribute(nm,value);//can add multiple using method chaining
 return "display/display2"; 
}


9. Render all available users (fetched from DB)

New module (Framework)
 - Spring Data Access Module 
 - JDBC 
 - ORM (Hibernate)


10. Spring MVC Hibernate Integration
- Configurations efforts (XML )
 - pom.xml , web.xml , spring-servlet.xml 
- For hibernate configuration 
 - hibernate.persistence.xml 
  - Beans 
   1. DataSource bean (DBCP)
    - Apache - DBCP (DB properties , pool size - min & max)

    2. Supplier of SessionFactory
   - Vendor : Spring ORM
   - o.s.orm.hibernate5.LocalSessionFactoryBean 
   - properties : hibernate properties , packagesToScan - com.jobprtal.entities

	3. Configure Spring supplied 
     - o.s.orm.hibernate5.HibernateTransactionManger 
     4. Enable Tx annotation




































 
3. Spring MVC Hibernate Integration
4. Enter Spring Boot (If time permits)


Extra  Help with JPQL 
5. Solve -
Get the applied jobs by specific candidate 
I/p - candidate id 
Details - job title , salary , company name , applied date , application status
JPQL - select new com.jobportal.dtos.AppliedJobsDetails(j.title,j.salary,c.companyName,ja.createdOn,ja.status) from JobApplication ja join ja.appliedJob j join j.myCompany c where ja.applicant.id=:candidateId 

6. Get the available jobs , not yet applied by specific candidate 
I/p - candidate id
Details - title , salary , requiredExperienceInYears , job type

JPQL - select new com.jobportal.dtos.AvailableJobs(j.title,j.salary,j.requiredExperienceInYears,j.jobType) from Job j where j.status =:sts and j.id not exists (select ja.appliedJob.id from JobApplication ja where ja.applicant.id=:candidateId)