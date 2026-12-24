Spring Data JPA – Complete Examples for the Job Portal Project



The objective is to understand not just how to write a query, but also:
- Which queries Spring Data JPA generates automatically.
- When to use derived query methods versus JPQL.
- How to work with entity associations using joins.
- How to write subqueries.
- How to solve the N+1 SELECT problem.
- How to use JOIN FETCH and @EntityGraph.
- How to return DTOs instead of entities.
- How to combine pagination, sorting and custom queries.
1. Our Job Portal entity relationships
Let's first establish the entity model we will use.
Company   1<------>* Job

id, name, email, location, industry

One-to-Many (bi dir)

Job.  1<-----* JobApplication

id, title, description, salary, location, jobType, status, requiredExperienceYears, postedDate


JobApplication

id, candidate, job, appliedOn, applicationStatus

Many-to-One

Candidate. 1   <----- * JobApplication

id, profile, loginDetails


The important associations are:
Entity	Association
Company → Job	OneToMany
Job → Company	ManyToOne
Candidate → JobApplication	OneToMany
JobApplication → Candidate	ManyToOne
JobApplication → Job	ManyToOne

We will assume these Java property names:
// Job
private Company myCompany;

// JobApplication
private Candidate myCandidate;
private Job myJob;

// Candidate
private CandidateProfile profile;
private LoginDetails loginDetails;




Part A – Derived Query Methods
2. Basic derived queries
Spring Data JPA can generate queries automatically by interpreting repository method names.

No need to write SQL or JPQL!

Consider:
public interface JobRepository
        extends JpaRepository<Job, Long> {
}


2.1 Find all jobs
List<Job> findAll(); //inherited query


Equivalent SQL:
SELECT * FROM job;


2.2 Find a job by ID
Already provided by JpaRepository:
Optional<Job> findById(Long id);


2.3 Find jobs by title
List<Job> findByTitle(String title);


2.4 Find jobs by location
List<Job> findByLocation(String location);


2.5 Find jobs by status
List<Job> findByStatus(JobStatus status);


2.6 Find jobs by job type
List<Job> findByJobType(JobType jobType);


2.7 Find jobs by salary greater than a value
List<Job> findBySalaryGreaterThan(double salary);


2.8 Find jobs by salary between two values
List<Job> findBySalaryBetween(
        double minSalary,
        double maxSalary);


2.9 Find jobs whose title contains a keyword
List<Job> findByTitleContainingIgnoreCase(
        String keyword);


For example:
jobRepository.findByTitleContainingIgnoreCase("java");

(This generates a LIKE query similar to:
SELECT *
FROM job
WHERE LOWER(title) LIKE '%java%';)


3. Derived queries with multiple conditions
Spring Data JPA supports And, Or, GreaterThan, LessThan, etc.

Example 1: Find available full-time jobs
List<Job> findByStatusAndJobType(
        JobStatus status,
        JobType jobType);


Usage:
jobRepository.findByStatusAndJobType(
        JobStatus.AVAILABLE,
        JobType.FULL_TIME);


Example 2: Find available jobs in a location
List<Job> findByStatusAndLocation(
        JobStatus status,
        String location);


Example 3: Find jobs with salary above a given amount and experience below a given number
List<Job> findBySalaryGreaterThanAndRequiredExperienceYearsLessThanEqual(
        double salary,
        int experience);


Example 4: Find jobs posted after a particular date
List<Job> findByPostedDateAfter(
        LocalDate date);


Example 5: Find jobs ordered by posted date
List<Job> findByStatusOrderByPostedDateDesc(
        JobStatus status);


4. Derived queries involving entity associations
This is  important in the Job Portal.

Suppose Job has:
@ManyToOne
@JoinColumn(name = "company_id")
private Company myCompany;


We can query jobs using properties of Company.

Example 1: Find all jobs posted by a particular company ID
List<Job> findByMyCompanyId(Long companyId);


Spring Data understands the nested property:

myCompany.id

Example 2: Find jobs posted by a company with a given name
List<Job> findByMyCompanyName(String companyName);


Example 3: Find available jobs posted by a particular company
List<Job> findByMyCompanyIdAndStatus(
        Long companyId,
        JobStatus status);


Important

You do not need to explicitly write a JOIN in these derived query methods.

Spring Data JPA understands the entity relationship and generates the required SQL.

Part B – Pagination and Sorting
5. Derived queries with Pageable
Suppose the company dashboard displays all its jobs, five jobs per page, sorted by posted date.

Repository:
Page<Job> findByMyCompanyId(
        Long companyId,
        Pageable pageable);


Service Layer :
Pageable pageable = PageRequest.of(
        0,
        5,
        Sort.by("postedDate").descending()
);

Page<Job> jobs =
        jobRepository.findByMyCompanyId(
                companyId, pageable);


Useful methods:
jobs.getContent();
jobs.getTotalElements();
jobs.getTotalPages();
jobs.getNumber();
jobs.hasNext();
jobs.hasPrevious();


You can also use:
List<Job> findByStatus(
        JobStatus status,
        Pageable pageable);


The difference:
- Page<T> provides total record and page information.
- Slice<T> provides information about whether another slice exists, without requiring a total count.
- List<T> returns only the records for the requested page.

Part C – Custom Queries using @Query
6. Why do we need @Query?
Derived query methods are convenient, but sometimes method names become too long or complicated.

For example:
findByMyCompanyIdAndStatusAndSalaryGreaterThanAndLocationContainingIgnoreCase(...)


For complex conditions, we can write our own JPQL query using @Query.

Example:
@Query("SELECT j FROM Job j WHERE j.status = :status")
List<Job> findJobsByStatus(
        @Param("status") JobStatus status);


Note :

JPQL uses entity names and Java property names, NOT database table and column names.

Compare:
SQL	JPQL
job	Job
company_id	j.myCompany.id
job_status	j.status
SELECT *	SELECT j

7. JPQL queries without joins
Example 1: Find available jobs with salary greater than a given amount
@Query("""
    SELECT j
    FROM Job j
    WHERE j.status = :status
    AND j.salary > :salary
    """)
List<Job> findAvailableJobsAboveSalary(
        @Param("status") JobStatus status,
        @Param("salary") double salary);


Example 2: Find jobs within a salary range
@Query("""
    SELECT j
    FROM Job j
    WHERE j.salary BETWEEN :min AND :max
    """)
List<Job> findJobsWithinSalaryRange(
        double min,
        double max);


Example 3: Search jobs by keyword and location
@Query("""
    SELECT j
    FROM Job j
    WHERE LOWER(j.title) LIKE LOWER(
        CONCAT('%', :keyword, '%'))
    AND LOWER(j.location) = LOWER(:location)
    AND j.status = :status
    """)
List<Job> searchJobs(
        String keyword,
        String location,
        JobStatus status);



Part D – Joins in JPQL
This is where entity relationships become particularly useful.
8. INNER JOIN
Suppose we want to find all jobs posted by companies belonging to a particular industry.

We have:
Job ---- ManyToOne ---- Company


JPQL:
@Query("""
    SELECT j
    FROM Job j
    JOIN j.myCompany c
    WHERE c.industry = :industry
    """)
List<Job> findJobsByCompanyIndustry(
        Industry industry);


- Job j: Job is the primary entity.
- j.myCompany: navigate the association from Job to Company.
- c: alias for Company.
- c.industry: access the Company's industry.
Equivalent conceptual SQL:
SELECT j.*
FROM job j
INNER JOIN company c
ON j.company_id = c.id
WHERE c.industry = ?;


Example 2: Find jobs posted by companies in a particular location
@Query("""
    SELECT j
    FROM Job j
    JOIN j.myCompany c
    WHERE c.location = :location
    """)
List<Job> findJobsByCompanyLocation(String location);


9. JOIN across multiple associations
Suppose we want to find all candidates who have applied for a particular job.

Relationships:
JobApplication
      |
      | ManyToOne
      |
   Candidate
      |
      | OneToOne
      |
  LoginDetails


Assuming Candidate has a loginDetails association:
@Query("""
    SELECT ja.myCandidate
FROM JobApplication ja
WHERE ja.myJob.id = :jobId
    """)
List<Candidate> findCandidatesByJobId(Long jobId);


We can also retrieve the candidate's email:
@Query("""
    SELECT ld.email
    FROM JobApplication ja
    JOIN ja.myCandidate c
    JOIN c.loginDetails ld
    WHERE ja.myJob.id = :jobId
    """)
List<String> findApplicantEmailsByJobId(Long jobId);


This is a useful example to explain how we navigate multiple entity associations in JPQL.
10. LEFT JOIN
Suppose we want to display all companies, including companies that haven't posted any jobs.
@Query("""
    SELECT c
    FROM Company c
    LEFT JOIN c.jobs j
    """)
List<Company> findAllCompanies();


Here:
- INNER JOIN returns companies having matching jobs.
- LEFT JOIN also retains companies without jobs.
One important distinction: a LEFT JOIN can produce multiple rows for a company if it has multiple jobs. If you only want each company once, use:
@Query("""
    SELECT DISTINCT c
    FROM Company c
    LEFT JOIN c.jobs j
    """)
List<Company> findAllCompaniesDistinct();


11. JOIN with GROUP BY and COUNT
Suppose the company dashboard needs to display the number of applicants for each job.
@Query("""
    SELECT ja.myJob.id, COUNT(ja.id)
    FROM JobApplication ja
    GROUP BY ja.myJob.id
    """)
List<Object[]> getApplicantCounts();


Each array contains:
- Index 0: Job ID
- Index 1: Applicant count
Usage:
for (Object[] row : repository.getApplicantCounts()) {

    Long jobId = (Long) row[0];
    Long count = (Long) row[1];

    System.out.println(jobId + " : " + count);
}


This works, but Object[] is not very convenient.

We will improve this using DTO projections later.

Part E – Subqueries
12. Understanding subqueries
A subquery is a query inside another query.

Let's use an important requirement from your Candidate Dashboard.

Requirement: Display all available jobs that the signed-in candidate has NOT applied for.

Suppose Candidate ID is 10.

We need:
1. All jobs whose status is AVAILABLE.
2. Exclude jobs for which Candidate 10 already has an entry in JobApplication.
12.1 Incorrect approach to avoid
You might think of writing:
SELECT j
FROM JobApplication ja
JOIN ja.myJob j
WHERE ja.myCandidate.id <> 10


This is incorrect for the requirement.

Why?

Suppose Job 101 has two applicants:
Job	Candidate
101	10
101	20

The query finds the row for Candidate 20 because 20 is not equal to 10.

Consequently, Job 101 appears in the result, even though Candidate 10 has already applied!

The condition filters individual application records, not jobs.
12.2 Correct approach – NOT EXISTS
@Query("""
    SELECT j
    FROM Job j
    WHERE j.status = :status
    AND NOT EXISTS (
        SELECT ja.id
        FROM JobApplication ja
        WHERE ja.myJob = j
        AND ja.myCandidate.id = :candidateId
    )
    """)
List<Job> findAvailableJobsNotAppliedByCandidate(
        Long candidateId,
        JobStatus status);


Let's understand this step by step.

Outer query:
SELECT j
FROM Job j
WHERE j.status = AVAILABLE


This identifies all available jobs.

Inner query:
SELECT ja.id
FROM JobApplication ja
WHERE ja.myJob = j
AND ja.myCandidate.id = 10


For every job being considered by the outer query, the inner query checks whether an application exists for Candidate 10.

NOT EXISTS:

If the inner query returns no matching application, the job is included.

If an application exists, the job is excluded.
How NOT EXISTS works
Outer query

Pick an available job, say Job 101.


Inner query

Does Candidate 10 have an application for Job 101?


YES

Exclude Job 101

NOT EXISTS is false.


NO

Include Job 101

NOT EXISTS is true.




Notice the correlation:
WHERE ja.myJob = j


The inner query refers to the current Job (j) from the outer query.

This is called a correlated subquery.
13. Other useful subquery examples
Example 1: Find companies that have posted at least one job
@Query("""
    SELECT c
    FROM Company c
    WHERE EXISTS (
        SELECT j.id
        FROM Job j
        WHERE j.myCompany = c
    )
    """)
List<Company> findCompaniesWithJobs();


Example 2: Find companies that have never posted a job
@Query("""
    SELECT c
    FROM Company c
    WHERE NOT EXISTS (
        SELECT j.id
        FROM Job j
        WHERE j.myCompany = c
    )
    """)
List<Company> findCompaniesWithoutJobs();


Example 3: Find jobs whose salary is greater than the average salary
@Query("""
    SELECT j
    FROM Job j
    WHERE j.salary > (
        SELECT AVG(j2.salary)
        FROM Job j2
    )
    """)
List<Job> findJobsAboveAverageSalary();


Example 4: Find candidates who have applied to at least one job
@Query("""
    SELECT c
    FROM Candidate c
    WHERE EXISTS (
        SELECT ja.id
        FROM JobApplication ja
        WHERE ja.myCandidate = c
    )
    """)
List<Candidate> findCandidatesWhoApplied();



Part F – JOIN FETCH and the N+1 SELECT Problem
This is one of the most important topics in Spring Data JPA.
14. Understanding the N+1 SELECT problem
Suppose we want to display all jobs along with their company names.

Our Job entity has:
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "company_id")
private Company myCompany;


Repository:
List<Job> findAll();


Service:
List<Job> jobs = jobRepository.findAll();

for (Job job : jobs) {
    System.out.println(
        job.getTitle() + " - " +
        job.getMyCompany().getName()
    );
}


What happens internally?

Step 1: Hibernate executes one SELECT to fetch all jobs.
SELECT * FROM job;


Suppose we have 10 jobs.

Step 2: While accessing job.getMyCompany().getName(), Hibernate needs to fetch the associated Company.

It may execute additional SELECT statements:
SELECT * FROM company WHERE id = 1;

SELECT * FROM company WHERE id = 2;

SELECT * FROM company WHERE id = 3;


And so on, depending on the companies referenced and the persistence context.
N+1 SELECT
Initial query
1 SELECT

Fetch 10 Jobs
Association queries
Up to 10 SELECTs

Fetch associated Companies

1 + N
For 10 jobs, potentially 11 SELECT statements if every job references a different company.

A clarification: N+1 does not necessarily mean exactly N additional queries. Hibernate's first-level cache and association reuse can reduce the number of queries.
Why is this a problem?
- Unnecessary database round trips.
- Increased response time.
- Poor performance when the number of records increases.
- More database load.
15. Solution 1 – JOIN FETCH
We can fetch Jobs and their associated Companies in a single query.

Repository:
@Query("""
    SELECT j
    FROM Job j
    JOIN FETCH j.myCompany
    """)
List<Job> findAllJobsWithCompany();


SQL generated conceptually:
SELECT j.*, c.*
FROM job j
INNER JOIN company c
ON j.company_id = c.id;


Now:
List<Job> jobs =
        jobRepository.findAllJobsWithCompany();

for (Job job : jobs) {
    System.out.println(
        job.getTitle() + " - " +
        job.getMyCompany().getName()
    );
}


No additional SELECT is needed to initialize the fetched company association.

Important distinction:
JOIN	                                                            JOIN FETCH
Joins entities for query conditions/results	   Joins entities and fetches the associated            entity               
Does not necessarily initialize the association	Initializes the fetched association
Used for filtering and selecting	                        Used to control fetching

For example:
// Regular JOIN
@Query("""
    SELECT j
    FROM Job j
    JOIN j.myCompany c
    WHERE c.industry = :industry
    """)
List<Job> findJobsByIndustry(Industry industry);


// JOIN FETCH
@Query("""
    SELECT j
    FROM Job j
    JOIN FETCH j.myCompany
    """)
List<Job> findJobsWithCompany();


You can combine both:
@Query("""
    SELECT j
    FROM Job j
    JOIN FETCH j.myCompany c
    WHERE c.industry = :industry
    """)
List<Job> findJobsByIndustryWithCompany(
        Industry industry);


16. Fetching multiple associations
Suppose a Candidate has:
@OneToOne
private CandidateProfile profile;

@OneToOne
private LoginDetails loginDetails;


And we want to fetch Candidate along with both associations.
@Query("""
    SELECT c
    FROM Candidate c
    JOIN FETCH c.profile
    JOIN FETCH c.loginDetails
    WHERE c.id = :candidateId
    """)
Optional<Candidate> findCandidateWithDetails(
        Long candidateId);


This fetches Candidate, CandidateProfile and LoginDetails together.

If either association is optional, consider LEFT JOIN FETCH instead of JOIN FETCH, because an inner join excludes records without the associated row.
17. Fetching collections using JOIN FETCH
Suppose Company has:
@OneToMany(mappedBy = "myCompany")
private List<Job> jobs;


We want all companies along with their jobs.
@Query("""
    SELECT DISTINCT c
    FROM Company c
    LEFT JOIN FETCH c.jobs
    """)
List<Company> findAllCompaniesWithJobs();


Why DISTINCT?

A company with five jobs generates five joined rows at the SQL level. We want each Company entity only once in the returned result.

A caution about collection fetch joins and pagination:

Avoid directly combining a collection JOIN FETCH with Pageable on large datasets. Hibernate may need to paginate in memory or produce inefficient results.

A better approach is:
1. Fetch a page of Company IDs.
2. Fetch those Companies with their Jobs using a second query.
3. Preserve the original page ordering if needed.
For example:
@Query("""
    SELECT c.id
    FROM Company c
    ORDER BY c.name
    """)
Page<Long> findCompanyIds(Pageable pageable);


Then:
@Query("""
    SELECT DISTINCT c
    FROM Company c
    LEFT JOIN FETCH c.jobs
    WHERE c.id IN :ids
    """)
List<Company> findCompaniesWithJobs(
        Collection<Long> ids);


This is a useful technique for larger applications.
18. Solution 2 – @EntityGraph
There is another elegant way to avoid N+1 SELECT problems.

Instead of writing JOIN FETCH in JPQL, we can use @EntityGraph.

Example:
@EntityGraph(attributePaths = {"myCompany"})
List<Job> findAll();


Spring Data JPA uses an entity graph to specify which associations should be fetched for this query.

Another example:
@EntityGraph(attributePaths = {
    "profile",
    "loginDetails"
})
Optional<Candidate> findById(Long id);


Comparison:
JOIN FETCH	@EntityGraph
Written inside JPQL	Specified using an annotation
Explicit join in the query	Specifies the fetch plan
Useful for complex custom queries	Convenient for derived queries
Gives control over join conditions	Keeps repository methods cleaner



Part G – Custom Queries Returning DTOs
19. Why should we return DTOs instead of Entities?
Suppose your Candidate Dashboard needs to display:
- Job ID
- Job title
- Salary
- Company name
- Job location
- Posted date
One approach is to return a list of Job entities.
List<Job> jobs = jobRepository.findAll();


But this has disadvantages:
1. You may fetch unnecessary entity fields.
2. You may encounter N+1 SELECT problems.
3. Entity associations can cause serialization problems.
4. You expose your persistence model to the frontend.
5. You may accidentally expose fields that shouldn't be returned.
A better approach is to fetch only the required fields and populate a DTO.
20. Approach 1 – JPQL constructor expression
Let's create a DTO.
@Getter
@Setter
@AllArgsConstructor
public class JobSummaryDTO {

    private Long jobId;

    private String title;

    private Double salary;

    private String companyName;

    private String location;

    private LocalDate postedDate;
}


Repository:
@Query("""
    SELECT new com.example.dto.JobSummaryDTO(
        j.id,
        j.title,
        j.salary,
        c.name,
        j.location,
        j.postedDate
    )
    FROM Job j
    JOIN j.myCompany c
    WHERE j.status = :status
    """)
List<JobSummaryDTO> findJobSummaries(
        JobStatus status);


Notice this syntax:
SELECT new com.example.dto.JobSummaryDTO(...)


This is called a JPQL constructor expression.

Important points:
- The DTO needs a matching constructor.
- The package name must be fully qualified.
- The constructor argument order and types must match.
- JPQL selects only the requested fields.
There is no need to fetch complete Job and Company entities.
20.1 DTO query with pagination
@Query(
    value = """
        SELECT new com.example.dto.JobSummaryDTO(
            j.id,
            j.title,
            j.salary,
            c.name,
            j.location,
            j.postedDate
        )
        FROM Job j
        JOIN j.myCompany c
        WHERE j.status = :status
        """,
    countQuery = """
        SELECT COUNT(j)
        FROM Job j
        WHERE j.status = :status
        """
)
Page<JobSummaryDTO> findJobSummaries(
        JobStatus status,
        Pageable pageable);


The count query is used to calculate pagination information.
21. Approach 2 – DTO for Company Dashboard
Suppose the company wants to see the number of applicants for each job.

Create:
@Getter
@AllArgsConstructor
public class JobApplicantCountDTO {

    private Long jobId;

    private String jobTitle;

    private Long applicantCount;
}


Repository:
@Query("""
    SELECT new com.example.dto.JobApplicantCountDTO(
        j.id,
        j.title,
        COUNT(ja.id)
    )
    FROM Job j
    LEFT JOIN JobApplication ja
        ON ja.myJob = j
    WHERE j.myCompany.id = :companyId
    GROUP BY j.id, j.title
    """)
List<JobApplicantCountDTO> findJobApplicantCounts(
        Long companyId);


Why LEFT JOIN?

Because we also want to show jobs that have zero applicants.

With INNER JOIN, jobs without applicants would disappear.

The result might look like:
Job ID	Job title	Applicants
101	Java Developer	15
102	React Developer	8
103	Python Developer	0

22. Approach 3 – DTO for applicants of a particular job
This is another important requirement from your project.

When a company selects a particular job, display all applicants.

Let's create:
@Getter
@AllArgsConstructor
public class ApplicantDTO {

    private Long candidateId;

    private String firstName;

    private String lastName;

    private String email;

    private LocalDate appliedOn;
}


Repository:
@Query("""
    SELECT new com.example.dto.ApplicantDTO(
        c.id,
        p.firstName,
        p.lastName,
        ld.email,
        ja.appliedOn
    )
    FROM JobApplication ja
    JOIN ja.myCandidate c
    JOIN c.profile p
    JOIN c.loginDetails ld
    WHERE ja.myJob.id = :jobId
    """)
List<ApplicantDTO> findApplicantsByJobId(
        Long jobId);


Here we are navigating:
JobApplication
      |
      | JOIN
      v
   Candidate
      |
      +------ CandidateProfile
      |
      +------ LoginDetails


We return only the required information, rather than returning complete Candidate entities.

This is an excellent real-world example of JPQL joins and DTO projections working together.

Part H – Interface-based Projections
23. Another way to return selected fields
Spring Data JPA supports interface-based projections.

Instead of creating a DTO class with a constructor, create an interface.
public interface JobSummaryProjection {

    Long getId();

    String getTitle();

    Double getSalary();

    String getLocation();
}


Repository:
List<JobSummaryProjection> findByStatus(
        JobStatus status);


Spring Data JPA retrieves the required properties and provides an implementation of the projection interface.

You can also use projections with custom queries:
public interface ApplicantCountProjection {

    Long getJobId();

    Long getApplicantCount();
}


@Query("""
    SELECT j.id AS jobId,
           COUNT(ja.id) AS applicantCount
    FROM Job j
    LEFT JOIN JobApplication ja
        ON ja.myJob = j
    WHERE j.myCompany.id = :companyId
    GROUP BY j.id
    """)
List<ApplicantCountProjection> getApplicantCounts(
        Long companyId);


Notice that aliases must match the getter property names.
DTO class vs Interface projection
DTO class	Interface projection
Requires constructor	No explicit constructor
Uses JPQL SELECT new	Uses aliases matching getters
Explicitly defined object	Spring Data provides projection implementation
Good for custom API responses	Convenient for simple read-only views

My recommendation: teach both, but use DTO classes for your Job Portal API responses.

Part I – JobApplication Repository Examples
24. Derived queries for JobApplication
Let's consider some practical requirements.
public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {
}


Example 1: Find applications submitted by a candidate
List<JobApplication> findByMyCandidateId(
        Long candidateId);


Example 2: Find applications for a particular job
List<JobApplication> findByMyJobId(
        Long jobId);


Example 3: Check whether a candidate has applied for a particular job
boolean existsByMyCandidateIdAndMyJobId(
        Long candidateId,
        Long jobId);


This is particularly useful before accepting a new application.

Service:
if (repository.existsByMyCandidateIdAndMyJobId(
        candidateId, jobId)) {

    throw new RuntimeException(
        "Already applied for this job");
}


Remember that your database should also enforce the unique constraint on (candidate_id, job_id) to prevent duplicate applications during concurrent requests.

Example 4: Count applications for a particular job
long countByMyJobId(Long jobId);


Example 5: Find applications by candidate and application status
List<JobApplication>
findByMyCandidateIdAndApplicationStatus(
        Long candidateId,
        ApplicationStatus status);



Part J – Modifying Queries
25. UPDATE and DELETE using @Modifying
So far, we have mainly seen SELECT queries.

Spring Data JPA also supports custom UPDATE and DELETE queries.
Example 1: Mark a job as unavailable
@Modifying
@Transactional
@Query("""
    UPDATE Job j
    SET j.status = :status
    WHERE j.id = :jobId
    """)
int updateJobStatus(
        Long jobId,
        JobStatus status);


Usage:
jobRepository.updateJobStatus(
        101L,
        JobStatus.UNAVAILABLE);


@Modifying tells Spring Data JPA that this is not a SELECT query.

It also returns the number of affected records.
Example 2: Delete a particular application
@Modifying
@Transactional
@Query("""
    DELETE FROM JobApplication ja
    WHERE ja.id = :applicationId
    """)
int deleteApplication(Long applicationId);


Important: Bulk UPDATE and DELETE queries bypass normal entity-by-entity dirty checking. Already-loaded entities may become stale in the persistence context.

For that reason, consider:
@Modifying(
    flushAutomatically = true,
    clearAutomatically = true
)


when appropriate.

Also, remember that bulk operations bypass normal entity lifecycle callbacks and cascade behaviour.

Part K – Putting Everything Together
26. Which query should I use?

Requirement	Recommended approach
Find jobs by status	Derived query
Find jobs by company ID	Derived query
Find jobs by salary range	Derived query or JPQL
Find jobs by company industry	JPQL JOIN
Find companies without jobs	NOT EXISTS
Find jobs not applied by candidate	NOT EXISTS
Find jobs above average salary	Subquery
Fetch jobs with company	JOIN FETCH
Fetch candidate with profile	JOIN FETCH / EntityGraph
Fetch company with jobs	LEFT JOIN FETCH
Applicant count per job	GROUP BY + DTO
Applicant list for a job	JOIN + DTO
Dashboard job summaries	DTO projection
Update job status	@Modifying
Paginated job search	Pageable + JPQL

27. Important distinctions to remember
JOIN vs JOIN FETCH vs DTO projection
JOIN
Purpose: Access associated entities for query conditions or results.
SELECT j
FROM Job j
JOIN j.myCompany c
WHERE c.industry = :industry




JOIN FETCH
Purpose: Fetch an association along with the root entity.
SELECT j
FROM Job j
JOIN FETCH j.myCompany




DTO projection
Purpose: Retrieve only the fields needed by the application.
SELECT new com.example.dto.JobSummaryDTO(
    j.id, j.title, c.name
)
FROM Job j
JOIN j.myCompany c




A few additional points worth teaching:
1. JOIN FETCH is not a replacement for every DTO query. If you only need a few fields, DTO projection is usually more efficient.
2. EAGER fetching is not a general solution to N+1. It can cause unnecessary fetching and additional queries.
3. LAZY fetching is generally a sensible starting point for associations, with fetch plans selected according to the use case.
4. JOIN FETCH with collection associations needs special care when pagination is involved.
5. Always inspect the generated SQL and query count when teaching performance optimisation.

Part L – Practice Exercises 


1.
Find all jobs with salary greater than 10 lakhs.





2.
Find all jobs posted by a particular company.





3.
Find jobs containing the word Spring in their title, ignoring case.





4.
Find candidates who have applied for Job ID 101.





5.
Find companies that have not posted any jobs.





6.
Find jobs not applied for by Candidate ID 10.





7.
Fetch all jobs along with their associated companies in one query.





8.
Find the number of applicants for each job posted by a company.





9.
Display applicant names and email addresses for a particular job.




10.
Update the status of a job using a custom query.




