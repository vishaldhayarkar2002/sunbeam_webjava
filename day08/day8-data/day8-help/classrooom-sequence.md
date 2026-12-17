Job Portal
- Are there any repetitive columns ?
- Yes
- id ,created on , last updated
OOP -
Inheritance - avoids redundancy and increases reusability
Enter 
JPA Inheritance
Supports 4 different inheritance strategies 
1. Single Table inheritance
Eg. Payment <- UPIPayment , CardPayment
JPA (Hibernate) creates single table to store all the fields
Advantage - no joins , fastest !
Disadvantage- not normalized
Use case - More common fields added in the super class , lesser specific fields in the subclass

2. Joined Table inheritance
Eg. Payment <- UPIPayment , CardPayment
JPA (Hibernate) creates a table for super class
- Eg. PK payment_id , common fields added in this table.
It creates separate tables for separate sub classes
 - Adds only a FK that references to PK of the parent table
Advantage - normalized 
Disadvantage-less performant than single table inheritance.

3. Table per concrete subclass strategy
- JPA creates a table per subclass & adds inherited as well as specific fields
- less used in production

4. MappedSuperclass inheritance 
Create a super class (abstract | concrete)
- @MappedSuperclass
- Add common fields (id , created on , last updated , for optimistic locking - version)
- JPA doesn't create a table for this
- Since it's non-entity , don't add @Entity , @Table
- All entities extend from this base class

Configuring Job Portal entities
1. 
 To replace inherited column by sub class specific names
 
@AttributeOverride(name = "id",column = @Column(name="user_id"))

2. In dev phase till the entity design is not finalized 
- use hbm2ddl.auto = create
=> Hibernate drops all the tables upon startup & re creates them.

3. Enter entity-entity associations
- HAS-A relationship
Eg. Candidate HAS-A LoginDetails
- simply add a field in Candidate class
private LoginDetails myDetails;

Types of associations between the entities is typically 
- aggregation
(Since entities have independent life cycle , separate IDs , data will be stored in a separate table)
Multiplicity
One-one
One-many
Many-one
Many-many

Exists in DB world
Directionality
- uni directional
- bi directional

4. Establish uni directional association between Candidate & LoginDetails
Candidate 1------>1  LoginDetails
Eg. Candidate HAS-A LoginDetails
- simply add a field in Candidate class
private LoginDetails myDetails;

5.After adding above field
Problem - Hibernate throws MappingException
Cause - Missing annotation (ambiguity between one-one or many-one)
Solution - Add JPA mapping annotation 
@OneToOne
@OneToMany
@ManyToOne
@ManyToMany

Option - @OneToOne

6. To customize FK column name & add not null constraint
@JoinColumn(name="user_id",nullable=false)

7. Establish uni directional association between Job & Company (many -> one)
Job *------->1 Company


Job - many , child recs , FK , owning side (=side containing FK )
Company - one , parent rec , non owning side (inverse side )

Eg . In Job Entity 
@ManyToOne
@JoinColumn(name="company_id" , nullable=false)
private Company myCompany; 

8. Establish uni dir many-many association between Jobs & Skills
(Many jobs require many skills)
Job *------>* Skill
In Job Entity

@ManyToMany //mandatory
@JoinTable(name="my_job_skills")
private List<Skill> skills; 

Modified to
ManyToMany //mandatory
@JoinTable(name="my_job_skills")
private Set<Skill> skills=new HashSet<>(); 


9. What is the type of the association  between Jobs & Candidates?
-many candidates applying for many jobs
-many to many

Eg . In Job entity class
@ManyToMany
@JoinTable(name="jobs_applications")
private Set<Candidate> candidates=new HashSet<>();

What will happen ?
Hibernate creates a link table
jobs_candidates 
Columns - Composite PK cols
job_id : FK -> jobs:PK
candidate_id : FK -> candidates:PK

BUT is this sufficient?
- NO , need more columns - cover letter , status , application date , last updated + FKs

In case of additional columns required in many-many
-Create a separate Entity : JobApplication extends BaseEntity
Then add associations (uni dir or bi dir) .

JobApplication *------>1 Job
Owning side - JobApplication  (FK column -> references  to PK jobs table)
Inverse side - Job

JobApplication *------->1 Candidate

Owning side - JobApplication  (FK column -> references  to PK candidates table)
Inverse side - Candidate

10. How to configure?
Public class JobApplication extends BaseEntity
{
.....
//JobApplication *------>1 Job
@ManyToOne
@JoinColumn(....)
Private Job appliedJob;

//JobApplication *------->1 Candidate
@ManyToOne
@JoinColumn(....)
Private Candidate applicant;


}


11. //to add composite unique constraint on multiple columns
@Table(name="job_applications",
uniqueConstraints = @UniqueConstraint(columnNames = {"job_id","candidate_id"}))

//To override multiple attributes inherited from Base class
@AttributeOverrides ({
	@AttributeOverride(name="id",column = @Column(name="application_id")),
	@AttributeOverride(name="createdOn",column = @Column(name="application_date"))
}
)


12. Establish a bi-directional association between Company & Jobs?

Company 1<------>*  Jobs
We have already established Job *---->1 Company

Simply establish  Company 1---->* Job

In Company Entity class

@OneToMany
private List<Job> jobs=new ArrayList<>();



13. After adding above 
-Hibernate created an extra join table - companies_jobs 
- for the association.
Is it really necessary? 
 - NO (since there already exists a FK - company_id in the jobs table - which is sufficient to join 2 tables)

Reason - In a bi-directional association , there are 2 sides to conside
- owning side (jobs)
- inverse side (companies)
Hibernate can't decide - which is the owning and which one is the inverse side .
It simply creates a join table (link table ) & adds composite PK - with FKs (job_id -> references to -> jobs PK ,  company_id -> PK of companies table)

Solution - add in @OneToMany (mappedBy="name of the field in the owning side")
When is mappedBy required - only in bi dir association 
Where it appears - inverse side
What should be its value - name of the field in the owning side




NOTE 
1.In one-one as well as many-many uni directional associations, a developer can decide the owning side . BUT in many-one association , many side MUST be the owning side , to retain normalization.
2. Gavin King suggestion
- For mapping many-many association , prefer Set over the List
- Since Set can detect the duplicates , List allows them
- While removing the entries in the join table (link table) , Set offers better performance than List.

3. Always initialize the Collection , otherwise you may get NullPointerException , while adding or removing elements from the collection

4. Always exclude association fields from toString
- otherwise hibernate may load un necessary additional data from DB
- In case of bi dir , it may result into Stack Overflow Error - due to recursion

5. While using Hashing based D.S
Must override the contract between hashCode & equals
(Equal objects MUST produce SAME hash code
Un equal objects should produce different hash codes - to ensure better separation - lesser hash collisions)
- Use Lombok annotation , (Eg.add in Skill class)
@EqualsAndHashCode(of={"names of unique valued fields"}, callSuper=false)


 


















 













 