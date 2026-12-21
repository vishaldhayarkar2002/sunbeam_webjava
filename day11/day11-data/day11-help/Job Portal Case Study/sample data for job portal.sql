-- =========================================================
-- 1. LOGIN_DETAILS (1 Admin, 5 Candidates, 3 Companies)
-- =========================================================
INSERT INTO login_details (user_id, created_on, last_updated, email, full_name, password, role, status) VALUES
(1, '2026-01-05', '2026-01-05 10:00:00.000000', 'admin@jobportal.com', 'Vikram Deshmukh', 'admin@123', 'ROLE_ADMIN', b'1'),
(2, '2026-01-10', '2026-01-10 11:15:00.000000', 'aarav.sharma@gmail.com', 'Aarav Sharma', 'pass123', 'ROLE_CANDIDATE', b'1'),
(3, '2026-01-12', '2026-01-12 09:30:00.000000', 'priya.patil@gmail.com', 'Priya Patil', 'pass123', 'ROLE_CANDIDATE', b'1'),
(4, '2026-01-15', '2026-01-15 14:20:00.000000', 'rohan.kulkarni@gmail.com', 'Rohan Kulkarni', 'pass123', 'ROLE_CANDIDATE', b'1'),
(5, '2026-01-18', '2026-01-18 16:45:00.000000', 'sneha.joshi@gmail.com', 'Sneha Joshi', 'pass123', 'ROLE_CANDIDATE', b'1'),
(6, '2026-01-20', '2026-01-20 12:10:00.000000', 'aditya.nair@gmail.com', 'Aditya Nair', 'pass123', 'ROLE_CANDIDATE', b'1'),
(7, '2026-01-22', '2026-01-22 10:05:00.000000', 'hr@technova.in', 'TechNova HR', 'comp123', 'ROLE_COMPANY', b'1'),
(8, '2026-01-25', '2026-01-25 11:40:00.000000', 'careers@finbridge.com', 'FinBridge Talent', 'comp123', 'ROLE_COMPANY', b'1'),
(9, '2026-01-28', '2026-01-28 15:00:00.000000', 'jobs@medcore.org', 'MedCore Recruitment', 'comp123', 'ROLE_COMPANY', b'1');

-- =========================================================
-- 2. CANDIDATES (Links to user_id 2..6)
-- =========================================================
INSERT INTO candidates (candidate_id, created_on, last_updated, address, dob, highest_qualification, linkedin_url, phone, status, total_experience_in_years, user_id) VALUES
(1, '2026-01-10', '2026-01-10 11:20:00.000000', 'Aundh, Pune, Maharashtra', '1999-05-14', 'B.E. Computer Engineering', 'https://linkedin.com', '9823011101', b'1', 3, 2),
(2, '2026-01-12', '2026-01-12 09:35:00.000000', 'Kothrud, Pune, Maharashtra', '2000-08-22', 'M.Sc. Computer Science', 'https://linkedin.com', '9823011102', b'1', 2, 3),
(3, '2026-01-15', '2026-01-15 14:25:00.000000', 'Wakad, Pune, Maharashtra', '1997-11-03', 'B.Tech Information Technology', 'https://linkedin.com', '9823011103', b'1', 5, 4),
(4, '2026-01-18', '2026-01-18 16:50:00.000000', 'Baner, Pune, Maharashtra', '2001-02-19', 'MCA', 'https://linkedin.com', '9823011104', b'1', 1, 5),
(5, '2026-01-20', '2026-01-20 12:15:00.000000', 'Indiranagar, Bengaluru, Karnataka', '1996-07-30', 'B.Tech Electronics & CS', 'https://linkedin.com', '9823011105', b'1', 6, 6);

-- =========================================================
-- 3. COMPANIES (Links to user_id 7..9)
-- =========================================================
INSERT INTO companies (company_id, created_on, last_updated, company_name, industry, location, status, user_id) VALUES
(1, '2026-01-22', '2026-01-22 10:10:00.000000', 'TechNova Solutions Pvt Ltd', 'INFORMATION_TECHNOLOGY', 'Pune', b'1', 7),
(2, '2026-01-25', '2026-01-25 11:45:00.000000', 'FinBridge Capital Services', 'BANKING', 'Mumbai', b'1', 8),
(3, '2026-01-28', '2026-01-28 15:05:00.000000', 'MedCore Health Systems', 'HEALTHCARE', 'Bengaluru', b'1', 9);

-- =========================================================
-- 4. SKILLS
-- =========================================================
INSERT INTO skills (skill_id, created_on, last_updated, category, skill_name) VALUES
(1, '2026-01-05', '2026-01-05 10:00:00.000000', 'Programming Language', 'Java'),
(2, '2026-01-05', '2026-01-05 10:00:00.000000', 'Backend Framework', 'Spring Boot'),
(3, '2026-01-05', '2026-01-05 10:00:00.000000', 'Database', 'MySQL'),
(4, '2026-01-05', '2026-01-05 10:00:00.000000', 'Frontend Framework', 'React'),
(5, '2026-01-05', '2026-01-05 10:00:00.000000', 'ORM / Persistence', 'Hibernate'),
(6, '2026-01-05', '2026-01-05 10:00:00.000000', 'DevOps & Cloud', 'Docker');

-- =========================================================
-- 5. JOBS (Links to company_id 1..3)
-- =========================================================
INSERT INTO jobs (job_id, created_on, last_updated, description, job_type, location, required_experience_in_years, salary, status, title, company_id) VALUES
(1, '2026-02-01', '2026-02-01 09:00:00.000000', 'Develop and maintain RESTful microservices using Java 21, Spring Boot, and MySQL.', 'FULL_TIME', 'Pune', 2, 1100000, 'AVAILABLE', 'Java Backend Developer', 1),
(2, '2026-02-03', '2026-02-03 10:30:00.000000', 'Build responsive web interfaces with React and integrate backend APIs.', 'FULL_TIME', 'Pune', 1, 850000, 'AVAILABLE', 'Frontend React Engineer', 1),
(3, '2026-02-05', '2026-02-05 11:15:00.000000', 'Design high-throughput payment processing services with Spring Boot and Hibernate.', 'FULL_TIME', 'Mumbai', 4, 1800000, 'AVAILABLE', 'Senior Core Banking Engineer', 2),
(4, '2026-02-08', '2026-02-08 14:00:00.000000', 'Optimize healthcare analytics databases, queries, and containerized deployments.', 'CONTRACT', 'Bengaluru', 3, 1400000, 'AVAILABLE', 'Database & DevOps Specialist', 3),
(5, '2026-02-10', '2026-02-10 16:00:00.000000', 'Assist in building internal reporting portals using Java and MySQL.', 'PART_TIME', 'Pune', 0, 450000, 'UNAVAILABLE', 'Junior Software Trainee', 1);

-- =========================================================
-- 6. MY_JOB_SKILLS (Composite PK: job_id, skill_id)
-- =========================================================
INSERT INTO my_job_skills (job_id, skill_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 5),
(2, 4),
(3, 1), (3, 2), (3, 3), (3, 5), (3, 6),
(4, 3), (4, 6),
(5, 1), (5, 3);

-- =========================================================
-- 7. JOB_APPLICATIONS (Unique constraint on job_id, candidate_id)
-- =========================================================
INSERT INTO job_applications (application_id, application_date, last_updated, cover_letter, status, candidate_id, job_id) VALUES
(1, '2026-02-12', '2026-02-14 10:00:00.000000', 'Experienced in Spring Boot microservices and MySQL optimization.', 'SHORTLISTED', 1, 1),
(2, '2026-02-13', '2026-02-13 15:20:00.000000', 'Passionate about building clean, accessible React applications.', 'UNDER_REVIEW', 2, 2),
(3, '2026-02-14', '2026-02-18 11:30:00.000000', '5 years of backend experience building financial APIs with Java and Hibernate.', 'HIRED', 3, 3),
(4, '2026-02-15', '2026-02-15 09:45:00.000000', 'Strong foundation in Java, Spring Boot, and relational databases.', 'APPLIED', 4, 1),
(5, '2026-02-16', '2026-02-19 17:10:00.000000', 'Hands-on experience scaling MySQL clusters and Docker pipelines.', 'SHORTLISTED', 5, 4),
(6, '2026-02-17', '2026-02-20 12:00:00.000000', 'Looking to transition into senior backend architecture roles.', 'REJECTED', 1, 3);
