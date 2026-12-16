Hibernate: create table candidates (candidate_id bigint not null, created_on date not null, last_updated datetime(6) not null, address varchar(500), dob date, highest_qualification varchar(255), linkedin_url varchar(255), phone varchar(15), status bit not null, total_experience_in_years integer, primary key (candidate_id)) engine=InnoDB
Hibernate: create table companies (company_id bigint not null, created_on date not null, last_updated datetime(6) not null, company_name varchar(100) not null, industry enum ('BANKING','EDUCATION','HEALTHCARE','HOSPITALITY','INFORMATION_TECHNOLOGY','PHARMACEUTICAL') not null, location varchar(50) not null, status bit not null, primary key (company_id)) engine=InnoDB
Hibernate: create table job_applications (application_id bigint not null auto_increment, application_date date not null, last_updated datetime(6) not null, cover_letter varchar(1000), status enum ('APPLIED','HIRED','REJECTED','SHORTLISTED','UNDER_REVIEW') not null, candidate_id bigint not null, job_id bigint not null, primary key (application_id)) engine=InnoDB
Hibernate: create table jobs (job_id bigint not null auto_increment, created_on date not null, last_updated datetime(6) not null, description varchar(1000) not null, job_type enum ('CONTRACT','FULL_TIME','PART_TIME') not null, location varchar(50) not null, required_experience_in_years integer not null, salary integer not null, status enum ('AVAILABLE','UNAVAILABLE') not null, title varchar(100) not null, company_id bigint not null, primary key (job_id)) engine=InnoDB
Hibernate: create table login_details (user_id bigint not null auto_increment, created_on date not null, last_updated datetime(6) not null, email varchar(100) not null, full_name varchar(50) not null, password varchar(255) not null, role enum ('ROLE_ADMIN','ROLE_CANDIDATE','ROLE_COMPANY'), status bit not null, primary key (user_id)) engine=InnoDB
Hibernate: create table my_job_skills (job_id bigint not null, skill_id bigint not null, primary key (job_id, skill_id)) engine=InnoDB
Hibernate: create table skills (skill_id bigint not null auto_increment, created_on date not null, last_updated datetime(6) not null, category varchar(255), skill_name varchar(100) not null, primary key (skill_id)) engine=InnoDB
Hibernate: alter table candidates drop index UK5ilb7049i3j8efmvh4w7adqxk
Hibernate: alter table candidates add constraint UK5ilb7049i3j8efmvh4w7adqxk unique (phone)
Hibernate: alter table companies drop index UKhj46lf87q00ohfd02njib276u
Hibernate: alter table companies add constraint UKhj46lf87q00ohfd02njib276u unique (company_name)
Hibernate: alter table job_applications drop index UKe6bj1uretpaatlv6nmxc2ubfs
Hibernate: alter table job_applications add constraint UKe6bj1uretpaatlv6nmxc2ubfs unique (job_id, candidate_id)
Hibernate: alter table login_details drop index UKk8dnqfyqoj4s6c67p9rfo9jp6
Hibernate: alter table login_details add constraint UKk8dnqfyqoj4s6c67p9rfo9jp6 unique (email)
Hibernate: alter table skills drop index UKqdkr64bxreqdbn6b4k9vumvp3
Hibernate: alter table skills add constraint UKqdkr64bxreqdbn6b4k9vumvp3 unique (skill_name)
Hibernate: alter table candidates add constraint FK1swgyplv230oq04ctvjs69wu0 foreign key (candidate_id) references login_details (user_id)
Hibernate: alter table companies add constraint FKr3wama6ehflal0natn7be9lmr foreign key (company_id) references login_details (user_id)
Hibernate: alter table job_applications add constraint FKo3u72jpkbhxolcpcw1slywurv foreign key (candidate_id) references candidates (candidate_id)
Hibernate: alter table job_applications add constraint FKqt4m3c9yiioi16kwsyjrl0cpl foreign key (job_id) references jobs (job_id)
Hibernate: alter table jobs add constraint FKrtmqcrktb6s7xq8djbs2a2war foreign key (company_id) references companies (company_id)
Hibernate: alter table my_job_skills add constraint FKo3o7f9mncyvl8b0uu65mv33aq foreign key (skill_id) references skills (skill_id)
Hibernate: alter table my_job_skills add constraint FKicpcbrb69ynq23fniji03uaww foreign key (job_id) references jobs (job_id)


Notice the difference:
- candidates.candidate_id is no longer AUTO_INCREMENT.
- companies.company_id is no longer AUTO_INCREMENT.
- Both columns are simultaneously Primary Keys and Foreign Keys referencing login_details.user_id.
This means the Candidate and Company share their primary key with LoginDetails.


INSERT INTO login_details
(user_id, created_on, last_updated, email, full_name, password, role, status)
VALUES
(1, '2026-01-10', NOW(), 'admin@jobportal.com', 'Admin User', 'admin@123', 'ROLE_ADMIN', 1),
(2, '2026-01-11', NOW(), 'aarav@gmail.com', 'Aarav Sharma', 'aar@123', 'ROLE_CANDIDATE', 1),
(3, '2026-01-12', NOW(), 'priya@gmail.com', 'Priya Deshmukh', 'pri@123', 'ROLE_CANDIDATE', 1),
(4, '2026-01-13', NOW(), 'rohan@gmail.com', 'Rohan Mehta', 'roh@123', 'ROLE_CANDIDATE', 1),
(5, '2026-01-14', NOW(), 'neha@gmail.com', 'Neha Kulkarni', 'neh@123', 'ROLE_CANDIDATE', 1),
(6, '2026-01-15', NOW(), 'hr@infosys.com', 'Infosys HR', 'inf@123', 'ROLE_COMPANY', 1),
(7, '2026-01-16', NOW(), 'careers@tcs.com', 'TCS HR', 'tcs@123', 'ROLE_COMPANY', 1),
(8, '2026-01-17', NOW(), 'jobs@techmahindra.com', 'Tech Mahindra HR', 'tech@123', 'ROLE_COMPANY', 1);


INSERT INTO candidates
(candidate_id, created_on, last_updated, address, dob,
 highest_qualification, linkedin_url, phone,
 status, total_experience_in_years)
VALUES
(2, '2026-01-11', NOW(), 'Pune, Maharashtra', '1998-05-12',
 'B.Tech Computer Science', 'https://linkedin.com/in/aarav',
 '9876543210', 1, 3),

(3, '2026-01-12', NOW(), 'Mumbai, Maharashtra', '1999-08-20',
 'MCA', 'https://linkedin.com/in/priya',
 '9876543211', 1, 2),

(4, '2026-01-13', NOW(), 'Bangalore, Karnataka', '1996-03-15',
 'B.E. Information Technology', 'https://linkedin.com/in/rohan',
 '9876543212', 1, 5),

(5, '2026-01-14', NOW(), 'Nashik, Maharashtra', '2000-11-25',
 'B.Sc Computer Science', 'https://linkedin.com/in/neha',
 '9876543213', 1, 1);

 INSERT INTO companies
(company_id, created_on, last_updated, company_name,
 industry, location, status)
VALUES
(6, '2026-01-15', NOW(), 'Infosys',
 'INFORMATION_TECHNOLOGY', 'Pune', 1),

(7, '2026-01-16', NOW(), 'TCS',
 'INFORMATION_TECHNOLOGY', 'Mumbai', 1),

(8, '2026-01-17', NOW(), 'Tech Mahindra',
 'INFORMATION_TECHNOLOGY', 'Pune', 1);


 INSERT INTO jobs
(job_id, created_on, last_updated, description,
 job_type, location, required_experience_in_years,
 salary, status, title, company_id)
VALUES
(1, '2026-02-01', NOW(), 'Develop REST APIs using Java and Spring Boot.',
 'FULL_TIME', 'Pune', 2, 800000, 'AVAILABLE', 'Java Developer', 6),

(2, '2026-02-02', NOW(), 'Develop frontend applications using React.',
 'FULL_TIME', 'Mumbai', 1, 600000, 'AVAILABLE', 'React Developer', 7),

(3, '2026-02-03', NOW(), 'Design and develop microservices using Spring Boot.',
 'FULL_TIME', 'Pune', 4, 1200000, 'AVAILABLE', 'Senior Java Developer', 8),

(4, '2026-02-04', NOW(), 'Work on Python REST APIs and database integration.',
 'CONTRACT', 'Bangalore', 1, 500000, 'AVAILABLE', 'Python Developer', 6),

(5, '2026-02-05', NOW(), 'Develop and maintain enterprise Java applications.',
 'FULL_TIME', 'Mumbai', 3, 1000000, 'UNAVAILABLE', 'Java Backend Developer', 7),

(6, '2026-02-06', NOW(), 'Work on SQL queries and database optimization.',
 'PART_TIME', 'Pune', 1, 400000, 'AVAILABLE', 'SQL Developer', 8);

 INSERT INTO skills
(skill_id, created_on, last_updated, category, skill_name)
VALUES
(1, '2026-02-01', NOW(), 'Backend', 'Java'),
(2, '2026-02-01', NOW(), 'Backend', 'Spring Boot'),
(3, '2026-02-01', NOW(), 'Frontend', 'React'),
(4, '2026-02-01', NOW(), 'Database', 'MySQL'),
(5, '2026-02-01', NOW(), 'Backend', 'Python'),
(6, '2026-02-01', NOW(), 'Backend', 'REST API'),
(7, '2026-02-01', NOW(), 'DevOps', 'Docker'),
(8, '2026-02-01', NOW(), 'DevOps', 'Kubernetes');

INSERT INTO my_job_skills (job_id, skill_id)
VALUES
(1, 1), (1, 2), (1, 4), (1, 6),
(2, 3), (2, 4),
(3, 1), (3, 2), (3, 4), (3, 6), (3, 7),
(4, 5), (4, 4), (4, 6),
(5, 1), (5, 2), (5, 8),
(6, 4);


INSERT INTO job_applications
(application_id, application_date, last_updated,
 cover_letter, status, candidate_id, job_id)
VALUES
(1, '2026-02-10', NOW(), 'Interested in Java development.',
 'APPLIED', 2, 1),

(2, '2026-02-11', NOW(), 'Experienced in Spring Boot.',
 'SHORTLISTED', 2, 3),

(3, '2026-02-12', NOW(), 'Interested in frontend development.',
 'UNDER_REVIEW', 3, 2),

(4, '2026-02-13', NOW(), 'Interested in Python development.',
 'REJECTED', 3, 4),

(5, '2026-02-14', NOW(), 'Experienced Java developer.',
 'HIRED', 4, 3),

(6, '2026-02-15', NOW(), 'Interested in backend development.',
 'APPLIED', 4, 5),

(7, '2026-02-16', NOW(), 'Interested in SQL development.',
 'APPLIED', 5, 6),

(8, '2026-02-17', NOW(), 'Interested in Java development.',
 'UNDER_REVIEW', 5, 1);