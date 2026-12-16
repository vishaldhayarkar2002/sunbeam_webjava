Dev Steps
1. Copy & import hibernate-template in the existing workspace.
2. Force update & Maven Build - clean compile
3. Create HibernateUtils class
- to build singleton SessionFactory
- Add static block
 3.1 Create Configuration object 
     -> call configure() : loads all props from hibernate.cfg.xml
     -> Method of Configuration class
     public SessionFactory buildSessionFactory() throws HibernateException
4. To use code first approach 
4.1 Create Entity class (POJO)
4.2 To Configure use either XML based instructions | annotations

JPA annotations
jakarta.persistence
mandatory annotations
- @Entity : class level annotation to declare entity class
- @Id : field level | property level (getter)
Eg - (user_id, created_on, last_updated, full_name, email, password, dob, phone, role, reg_amount)
5. Add <mapping> entry per Entity in hibernate.cfg.xml
6. Add more annotations 
- to customize table , columns etc.

Additionally
- @Transient , @Temporal , @Lob

7. Objective 
- Candidate Registration
8. Create Hibernate based DAO layer
8.1 Create UserDao interface
- String signUpCandidate(Candidate transientCandidate)
transient - exists ONLY in java heap , neither in L1 cacche nor in DB
8.2 Create UserDaoImpl implements UserDao
Steps (boilerplate code)
1. Get Session from SessionFactory
-API of SessionFactory
public Session openSession() throws HibernateException
OR
public Session getCurrentSession() throws HibernateException
2. Begin a Transaction
Session API
public Transacion beginTransaction() throws HibernateException
3. Add try-catch block to wrap CRUD work
try {
    ....Session API
    //end -> success
    tx.commit();
} catch(RuntimeException e)
{
    tx.rollback();
    re throw the same exception to caller
    throw e;
}
4. Session API , to insert a record
- public void persist(Object transientEntity) throws HibernateException

5. Retrieve user details by ID
Session API
public <T> T find(Class<T> entityClass,Object id) throws HibernateException
-Returns PERSISTENT entity in case of valid id
-otherwise null.
Eg. User user=session.find(User.class,userId);


What is Hibernate ?
Automatic persistence provider (DB)
ORM tool 
Bridges the gap between Object world & Db world
JPA implementor
- JPA : Java Persistence API (specification from Java EE | Jakarta EE 10/11)
- Implemented by most popular vendor - Hibernate
- Others -iBatis , Kodo, EclipseLink, JDO
- Abstraction of JDBC

Why ?
1. Open source & light weight framework
2. Hibernate provides complete DB independence
- It uses object oriented queries (JPQL - Java persistence query language ,HQL - Hibernate query language)
3. Offers internal DBCP (Database connection pool)
- improves scalability
- It creates internal DBCP at the start up.
- In case CRUD requirement , Hibernate simply takes out the exisitng idle connection from the DBCP & uses it. After the CRUD , pooled out connection returns to the pool - so that the same connection can be reused for further request prcoessing.
- At the end ,DBCP is cleaned up to release DB resources.
4. JDBC developer has to reach DB , get connection , prepare statements , set IN params, exec queries & process the results -> perform ORM
After setting up hibernate , it will automatically perform these steps.
5. Offers exception translation (from checked SQLException -> unchecked HibernateException)
6. Offers cachcing (L1 , L2 , Query Level)

Hibernate Architecture
(important blocks)
1. org.hibernate.Session
- interface
- Associated with 
 - L1 Cache (session level cache) - implicitly
 - wrapper(abstraction) around pooled out DB connection
- short lived
- light weight
- Provides CRUD API
 - persist,merge,remove,createQuery....

2. org.hibernate.SessionFactory
- interface
- provider of Session (openSession | getCurrentSession)
- represnts DBCP
- long lived
- heavy weight (typically created @ app start up , closed @ app shut down)
- singleton per app per DB
-immutable
- inherently thread safe
- extends AutoCloseable

3. org.hibernate.cfg.Configuration
- class
- It's configured using - <resources>/hibernate.cfg.xml
- singleton 
- Builder of SF

Important property in hibernate config file
hbm2ddl.auto=create|update|drop-create|validate|none
update - creates new table for Entity class(POJO) if none exists
         Othewise continues with the existing table.

