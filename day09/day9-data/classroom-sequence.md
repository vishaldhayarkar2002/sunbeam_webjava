Today's Agenda 
Revise Bi Directional association 
JPA Cascading 
Fetch Types 
lazy initialization 
Value Types 
Enter Spring IoC Container & Dependency Injection 
Spring Bean Life cycle


1.How will you establish this ?
Department 1<----->* Employee

Department - one , parent rec, inverse

public class Department extends BaseEntity {
...
//Department 1----->* Employee
+
@OneToMany(mappedBy="myDepartment")
Private List<Employee> employees=new ArrayList<>();

}



Employee - many , child recs, owning side (FK)

Public class Employee extends BaseEntity
{
 .....
 +
// Employee*---->1 Department
@ManyToOne
@JoinColumn(name="dept_id",nullable=false)
priavte Department myDepartment;
}

2. Solve

Candidate Sign Up
I/p login details + candidate specific  details
DB - parent rec inserted in login_details -> candidates child rec
CandidateDao
- String signUpCandidate(Candidate candidate);
After calling In Candidate Dao 
- session.save(candidate);
tx.commit();
Problem - Hibernate throws TransientValueException
Cause - While saving Candidate details , it comes across - un saved (transient) LoginDetails - can't continue with persistence 

Solution
1. Explicitly save login details first & then candidate details.
OR better alternative to reduce boilerplate code in DAO layer
Use Cascading

What is it ?
It is the property by which JPA can automatically propagate the changes from source entity -> its associated entity.
- Not applied at table level , but at the Entity level

How ?
Simply add the element in the mapping annotation
Eg. In Candidate class
@OneToOne(cascade=CasacadeType.ALL)
private LoginDetails details;

Details- 
cascade - CascadeType[]
CascadeType : enum
PERSIST - save operation
MERGE - update
REMOVE - delete
REFRESH - loading the state from DB(select)
DETACH - Removing from L1 cache

Combination of all of above :  ALL


What will happen ? (Assume hard delete)
Candidate c=session.find(Candidate.class,cid);
//c : persistent
session.remove(c);//c : removed
tx.commit();
Session.flush() -> dirty checking -> delete on candidate -> cascaded to login details
-> session.close()

3. Objective 
Get Company details by id


Company 1<----->* Job
C1  -- j1, j2,

Company Dao
Get Company Details
I/p company id

Problem - While accessing jobs' details in test case , Hibernate throws LazyInitializationException

Cause 
Any time you are trying to access , un fetched data (from DB) outside the session scope , Hibernate CAN NOT fetch the data - it throws exception

Un-fetched data is represented by - Hibernate created Proxy (using 3rd party libraries - CGLib | ByteBuddy ) 
Any access to proxy , outside session scope - results into an exception


Why ?
Hibernate uses default data fetch types
One-to-one , Many-To-one : EAGER
One-to-many , many-to-many : LAZY (for better performance)

1. Entity Layer solution 
Change default fetch type from LAZY -> EAGER
HOW ?
Add element in @OneToMany & @ManyToMany
fetch=FetchType.EAGER
Not recommended typically
Use case - when the size of many is small
Eg User *---* Role

OR

2. Continue with default fetch type=LAZY
DAO Layer solution
- Access the size of the collection before closing the session
Disadvantage - Getting the complete details using multiple select queries

OR

3. Highly recommended
- use "join fetch" keyword in JPQL
JPQL - select c from Company c left join fetch c.jobs where c.id=:cid


4. JPA Value Types



5. Enter Spring 

Why ?
1. It simplifies Java development 
- reduces boilerplate code

2. It offers support for building loosely coupled application
-improves testing , debugging & maintenance .

3. Offers readymade implementation of design patterns 
Eg. Singleton , prototype , Factory , MVC , Front Controller, Auto Tx management, Proxy ....
4. Supports in  writing unit testing as well as integration testing

...

What is it ?
1. Container
- It can manage the life cycle of any java object (POJO)
Spring bean - any java object whose life cycle is managed by SC (Spring Container)
Eg. Controller, Service , DAO (Repository) - managed by SC

2. Offers multiple frameworks (Framework of frameworks)
Eg. Spring Core , Spring Web MVC (servlet) , Spring ORM , Spring Transactions, Spring Boot, Spring Data , Spring AOP, Spring Security, Spring Cloud 


Entry Point of Spring
- Understand Tight coupling vs Loose Coupling

What is D.I(Dependency Injection)
- Standard design pattern which de couples dependents from their dependencies
- Instead of dependent objects managing their dependencies, SC will manage the dependencies here after.

In traditional programming 
- the control of managing the dependencies lies with dependents , causing tight coupling (i.e when the nature of dependency changes , you will have to make changes in the dependent)

Now onwards, since the control of managing dependencies lies with SC 
- it's Inversion of Control leading to loosely coupled architecture.

Hollywood principal - You don't call us , we will call you!
SC telling the dependent objects - you don't manage dependecies , I will manage them for you!

Dev Steps
1. Import either spring-core-template project 
OR
Can create Maven project from scratch

2. For Pure xml approach 
- Create spring bean configuration xml file
- <resources>

3. Add <bean> tags
Attributes
- id : bean unique identifier(mandatory)
- class : Fully qualified class name
- scope : singleton | prototype - available in standalone applications
    In Spring Web MVC - singleton | prototype | request | session | globalsession

globalsession - un available under servlet based Spring MVC , available under portlets.
Default scope=singleton

singleton - single bean instance will be created by SC and will be shared across multiple demands.


Prototype - a new bean instance will be created by SC per demand

4. lazy-init
- boolean attribute (default value - false )
Lazy-init : Applicable only singleton beans
Prototype scoped beans - are always loaded lazily one per demand.

5. init-method
- to specify the name of custom init method 
- SC invokes the custom init method , after D.I
- invokes for singleton & prototype.

6. destroy-method
- to specify the name of custom destroy method
- at the end of spring bean life cycle (i.e at the closing of SC)
- only called for singleton beans














































Project Tips
1. Do not configure uni directional one->many association
- since lesser performant
- Why - one side : inverse side 
Hibernate has to fire additional query to reach from inverse -> owning side






