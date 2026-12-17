Day 8

Copy & import job_portal_entities_template as existing project in WJP workspace

Refer to classroom-sequence.md & Advanced Hibernate Help available  on Git

After understanding the concept & steps

Either creates these entities from scratch & test them
OR
Solve this

Mandatory Exercise

Employee Management Service

Entity Layer only

Copy from hibernate-template & try to configure these associations from scratch, for employee management , with entities below

1. Department

name
location

2. Employee

fullName
email
salary


3. Address

street
city
country
pin code


4. Project

name
start date
end date
All these entities must have

id , creation date & last updated time stamp , inherited from BaseEntity
Establish these associations

Employee *------>1 Department

Employee 1 ------>1 Address

Project *----->* Employee



Should be saved in a separate DB - "ems"

Feel free to contact me in case of any queries