Today's Agenda


1.Debugger 
2.Single Table inheritance demo
3. XML - Download external resources
4. Has anyone tried ?
Use uni directional association
Job *---->1 Company (Remove bi directional association)
 Get the jobs posted by a company specified by company name
I/p company name
jpql=select j from Job j where j.myCompany.companyName=:compName

5. In a bi dir association , what will happen ?
select c.jobs from Company c where c.companyName=:name 
???????
6. 
Get the applied jobs by specific candidate
I/p - candidate id
Details - job title , company name , applied date , application status
- Interesting , do try over the weekend!


7. Revise Dependency Injection (D.I) & IoC
    
 - XML Based Configuration for Spring Container

Dev Steps
1. Create Maven project with spring dependencies
2. Create dependency & dependent POJOs
School <--- PublicSchool : dependent
Teacher <---- Eng , Sc , Maths Teacher : dependency
3. Add bean-config.xml : src/main/resources
4. Add <bean>
5. Add attributes
id - bean id 
class - F.Q bean class name
scope - singleton(stateless) | prototype(stateful)
lazy-init - false
init-method - both
Destroy-method - only for singleton


Modes of wiring (D.I) suppoted by SC
1.Explicit wiring
Meaning prog has to supply - java code(setters | parameterized ctors | factory method)
+ xml configuration
1.1 Constructor Based D.I
Used for mandatory dependencies(i.e dependency is created first n then dependent)
1. In dependent bean class - add parameterized ctor (one per /dependency)
2. In xml file
<constructor-arg name|type|index value|ref/> 
one per dependency
use value -for injecting prim types
use ref - for injecting depcy bean refs.

1.2 Setter based D.I
Used for optional dependencies(i.e dependent is created first n then dependency)
1. In dependent bean class - add a setter / per dependency
2. In xml file
<property name value|ref/> 
one per dependency
use value -for injecting prim types
use ref - for injecting depcy bean refs.

1.3 Factory method based D.I
SC can provide the dependecies even w/o any paramterized ctor or setters , using factory method
factory method=public static method returning bean instance
1. Add factory method in bean class
2. In xml 
add factory-method="nameOfFactroyMethod" attribute in the <bean> tag.
To supply args , to the factory method
 <constructor-arg name|type|index value|ref/> 

2. Enter auto wiring (implicit wiring)
<bean ..... autowire="no|byName|byType|constructor"/>
default  value of autowire="no"
2.1 autowire="byName|byType
Represent setter based D.I - for injecting optional dependencies.
Still needs to supply setters / depcy in depnt bean class
No need of <property> tags
In the absence of a match , SC still continues , BUT will cause B.L failure (NPExc)

autowire="byName" 
=> SC tries to match property name (derived via setter) with dependency bean id


autowire="byType" 
=> SC tries to match data type of the  property  (via setter) with data type of dependency bean
In case of multiple matches - SC throws the exception NoUniqueBeanDefinitionException & SC aborts!

2.2 autowire="constructor" 
Represents constructor based D.I - for injecting mandatory dependencies.
Still needs to supply parameterized constructor with argument / dependency  in dependent bean class
No need of <constructor-arg> tags
SC tries to match data type of constr arg with data type of dependency bean.

What will happen ?
1. In the absence of a match - SC throws exc - NoBeanDefinitionFoundException , aborts!
2. In case of multiple matches - SC throws the exception NoUniqueBeanDefinitionException n SC aborts!

3. In case of exact match - D.I succeeds.


Enter hybrid configuration approach

Hybrid approach(Reduced xml, reduced java code + majority annotations)

Steps in Spring programming using annotations

Remove all <bean> tags from the xml config file

0. To enable annotation support -- add context namespace & add the following
<context:annotation-config/> --- To tell SC --to enable class internal annotation support(eg --- AutoWired,PostConstruct,Predestroy,.....)
Add this
- to enable beans and context namespace

<beans xmlns="http://www.springframework.org/schema/beans"
	xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xmlns:context="http://www.springframework.org/schema/context"
	xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd
    http://www.springframework.org/schema/context http://www.springframework.org/schema/context/spring-context.xsd">


0.5 --- How to specify location(base pkg) of spring beans to SC?
<context:component-scan base-package="comma separated list of pkgs to specify spring beans"/>---
To specify base package/s for scanning spring beans

SC starts searching(scanning)  in specified pkgs (including sub-pkgs) ---for classes anno with stereotype annotations --- @Component,@Service,@Repository,@Controller,@RestController,@ControllerAdvice...


Basic class level annotations meant for  SC
Super type 
@Component --- spring managed bean class , w/o any specific logic
sub - type annotations
@Controller --- In Web MVC scenario -- for request handling bean
@Service --- Service layer (B.L) bean
@Repository --- DAO layer bean
@RestController -- RESTful web service provider bean

@ControllerAdvice -- global exc handler for all controllers
@RestControllerAdvice -- -- global exc handler for all rest controllers



1. @Component --- <bean id  class> --- SC interprets it & starts bean life-cycle.
eg --- 
package beans;
@Component("abc")
public class MyBean {...}
xml --- <bean id="abc" class="beans.MyBean"/>
OR
@Component
public class MyBean {...}
xml --- <bean id="myBean" class="beans.MyBean"/>

2. @Controller -- spring web MVC req handling controller
3. @Repository --- DAO layer class
4. @Service --- for service layer beans(B.L) .
5. @Scope(value="singleton|prototype|request|session")--- class level annotaion --- in xml via scope attribute.
6. @Lazy(true|false) ----class level anno -- lazy-init attribute
7. @PostConstruct ---method level anno - init-method ---method level
8. @PreDestroy ---method level anno-- destroy-method --- method level
9. @Required(true|false) --- setter method or parameterizd constr  ---tells SC if dependency is mandatory or optional-- def=true
10. @Autowired ---setter method or parameterized constr or any method or  field level 
eg --- TestTransport implements Transport {...}
 autowire="byType"
eg  -- field level annotation ---in ATMImpl bean (dependent)
@Autowired(required=true) //autowire=byType , mandatory by default (required=true)
private Transport myTransport;
Meaning -- no parameterised constr, no setter , no xml containing bean definition is required.
SC --- chks for any bean of Transport by type & injects it in ATMImpl
What if : SC comes across multiple matches : SC throws NoUniqueBeanDefinitionException
What if : SC doesn't find even a single match : SC throws NoBeanDefFoundException

11. @Autowired
@Qualifier("dependency bean id")
private Transport myTransport; ---- =>autowire="byName"(w/o a setter!) , field level DI
---spring supplied anno.
SC searches for a bean with id="test"
 
Single Match found : NO excs , field level D.I succeds!
Match not found : SC throws exception (UnSatisfiedDependencyException : NoBeanDefFoundExc)
Multiple Matches Found : Ambiguity => SC throws NoUniqueBeanDefinitionException


OR
@Resource(name="dependency bean id")
private Transport myTransport; ---- autowire="byName" , using Field level DI

--J2EE supplied via javax.annotation


SpEL --- spring expression language
dynamic expression languge ---spring(3.x) supplied -- to evaluate expressions dynamically.
#{SpEL expression} --- similar to  JSP EL --- SpEL allows --- getters,setters,constr invocation, static & non-static method invocations.

















 
 
 
 



