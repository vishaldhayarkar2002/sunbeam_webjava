Day 1

1. Revise Hibernate Architecture & Maven overview
2. Refer to sequence.md for the development steps
3. Refer to hibernate-architecture-and-dev-steps for more details

2. Hands on 
Copy & import hibernate-template in your WJP workspace.
Rename project , name & maven artifact id to day6-lab
Force update Maven project
R click -> Run as -> Maven Build -> goals
 - clean compile
 Confirm Maven dependencies (in Maven Local Repo)

3. Solve  Assignment , to create products table automatically

DB name - ecommerce

Typical product details

Table name - products

product id : Long (auto increment) - PK

name : string (unique) : varchar(50) - not null

product description : string : varchar(300) - not null

manufacture date : LocalDate - not null

price : Double - not null

available quantity : Integer - not null

category : enum (STATIONARY,SHOES,GRAINS,OIL...) - not null

creation date : date - auto generated

last updated - datetime - auto generated

4.Development & testing steps

 edit config file

 Create  HibernateUtils

 Create a Test case for checking if Hibernate is up & running

 Create Entity class & add entity entry in config file

 Run same test case to confirm auto table generation with customizations.

Create ProductDao & it's implementation class
- Insert new product details (via test case)
- Get Product details by its ID (via test case)



