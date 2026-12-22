1. Create Repository
@Repository
public interface LoginDetailsRepository
        extends JpaRepository<LoginDetails, Long> {
}




By extending JpaRepository, you get predefined methods:
save(user);

findById(id);

findAll();

deleteById(id);

existsById(id);

count();


No implementation is required!
2. Derived Query Methods
Spring Data JPA generates queries based on method names.
A. Find user by email
Optional<LoginDetails> findByEmail(String email);





Usage:
LoginDetails user = repository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));


B. Find users by role
List<LoginDetails> findByRole(Role role);


Usage:
List<LoginDetails> users =
        repository.findByRole(Role.ROLE_CANDIDATE);


C. Find users by status
List<LoginDetails> findByStatus(boolean status);


Usage:
List<LoginDetails> activeUsers =
        repository.findByStatus(true);


D. Find users by role AND status
List<LoginDetails> findByRoleAndStatus(
        Role role, boolean status);





E. Find users by first name
List<LoginDetails> findByFirstName(String firstName);


F. Find users whose first name starts with a given string
List<LoginDetails> findByFirstNameStartingWith(String prefix);


Example:
repository.findByFirstNameStartingWith("A");


Finds Amit, Aarav, etc.
G. Case-insensitive search
List<LoginDetails> findByFirstNameIgnoreCase(String firstName);


Example:
repository.findByFirstNameIgnoreCase("amit");


H. Search by containing characters
List<LoginDetails> findByFirstNameContainingIgnoreCase(String keyword);


Example:
repository.findByFirstNameContainingIgnoreCase("am");


Finds Amit, Ameya, etc.
3. Some useful query keywords
Keyword	        Meaning	            Example
And	                AND condition	    findByRoleAndStatus()
Or	                OR condition	    findByFirstNameOrLastName()
Between	        Range	             findByIdBetween()
StartingWith	Starts with	    findByFirstNameStartingWith()
EndingWith	Ends with	    findByLastNameEndingWith()
Containing	Contains	            findByFirstNameContaining()
IgnoreCase	Case insensitive	findByEmailIgnoreCase()
OrderBy	        Sorting	            findByStatusOrderByFirstNameAsc()
In	                Matches collection	findByRoleIn()
Not	                Negation	                findByRoleNot()
IsNull	        Checks NULL	        findByLastNameIsNull()

4. JPQL using @Query
Suppose we want to find all active candidates.
@Query("""
       SELECT u
       FROM LoginDetails u
       WHERE u.role = :role
       AND u.status = true
       """)
List<LoginDetails> findActiveUsersByRole(
        @Param("role") Role role);


Notice:
- LoginDetails is the entity name.
- u.role and u.status are Java entity properties.
- We are writing JPQL, not SQL.
Native SQL query
If we want to write actual SQL:
@Query(value = """
       SELECT *
       FROM login_details
       WHERE role = :role
       AND status = true
       """, nativeQuery = true)
List<LoginDetails> findActiveUsers(
        @Param("role") String role);


5. Sorting
Spring Data JPA provides the Sort class.
List<LoginDetails> findByStatus(
        boolean status, Sort sort);


Usage:
Sort sort = Sort.by("firstName").ascending();

List<LoginDetails> users =
        repository.findByStatus(true, sort);


For descending order:
Sort sort = Sort.by("firstName").descending();


6. Pagination
Suppose we have thousands of users. We don't want to retrieve all users at once.

Repository:
Page<LoginDetails> findByStatus(
        boolean status, Pageable pageable);


Service:
Pageable pageable =
        PageRequest.of(0, 5, Sort.by("firstName"));

Page<LoginDetails> page =
        repository.findByStatus(true, pageable);


Here:
- 0 = First page (zero-based indexing).
- 5 = Five records per page.
- Sort.by("firstName") = Sort by first name.
Useful methods on Page:
page.getContent();
page.getTotalElements();
page.getTotalPages();
page.getNumber();
page.hasNext();
page.hasPrevious();


7. Complete Repository 

@Repository
public interface LoginDetailsRepository
        extends JpaRepository<LoginDetails, Integer> {

    // Find by email
    Optional<LoginDetails> findByEmail(String email);

    // Check duplicate email
    boolean existsByEmail(String email);

    // Find by role
    List<LoginDetails> findByRole(Role role);

    // Find active/inactive users
    List<LoginDetails> findByStatus(boolean status);

    // Find by role and status
    List<LoginDetails> findByRoleAndStatus(
            Role role, boolean status);

    // Case-insensitive search
    List<LoginDetails> findByFirstNameIgnoreCase(
            String firstName);

    // Partial search
    List<LoginDetails> findByFirstNameContainingIgnoreCase(
            String keyword);

    // Sorting
    List<LoginDetails> findByStatusOrderByFirstNameAsc(
            boolean status);

    // Pagination
    Page<LoginDetails> findByStatus(
            boolean status, Pageable pageable);

    // Custom JPQL
    @Query("""
           SELECT u FROM LoginDetails u
           WHERE u.role = :role AND u.status = true
           """)
    List<LoginDetails> findActiveUsersByRole(
            @Param("role") Role role);
}


Security note: Do not create findByEmailAndPassword() for authentication. Fetch the user by email and verify the submitted password against the stored password hash using a password encoder.(Will be done in Spring Security)


1. Find all users having a particular last name.


List<LoginDetails> findByLastName(String lastName);



2. Find users whose email contains 'gmail'.


List<LoginDetails> findByEmailContainingIgnoreCase(String email);



3. Find all inactive candidates.


List<LoginDetails> findByRoleAndStatusFalse(Role role);



4. Check whether a user with a given email already exists.


boolean existsByEmail(String email);



5. Find users ordered by last name in descending order.


List<LoginDetails> findAllByOrderByLastNameDesc();