-- ==========================================
-- 1. LOGIN_DETAILS (1 Admin + 5 Candidates + 3 Companies = 9 Users)
-- ==========================================
INSERT INTO login_details (user_id, created_on, last_updated, email, full_name, password, role, status) VALUES
(1, '2026-12-01', '2026-12-01 10:00:00.000000', 'admin@jobportal.in', 'Vikram Deshmukh', 'admin@123', 'ROLE_ADMIN', b'1'),
(2, '2026-12-02', '2026-12-02 10:15:00.000000', 'rohan.kulkarni@gmail.com', 'Rohan Kulkarni', 'rohan@123', 'ROLE_CANDIDATE', b'1'),
(3, '2026-12-03', '2026-12-03 11:00:00.000000', 'sneha.patil@gmail.com', 'Sneha Patil', 'sneha@123', 'ROLE_CANDIDATE', b'1'),
(4, '2026-12-04', '2026-12-04 09:30:00.000000', 'amit.joshi@yahoo.com', 'Amit Joshi', 'amit@123', 'ROLE_CANDIDATE', b'1'),
(5, '2026-12-05', '2026-12-05 14:20:00.000000', 'priya.sharma@gmail.com', 'Priya Sharma', 'priya@123', 'ROLE_CANDIDATE', b'1'),
(6, '2026-12-06', '2026-12-06 16:45:00.000000', 'omkar.jadhav@gmail.com', 'Omkar Jadhav', 'omkar@123', 'ROLE_CANDIDATE', b'1'),
(7, '2026-12-07', '2026-12-07 12:00:00.000000', 'hr@infosyspune.com', 'Ananya Nair', 'infosys@123', 'ROLE_COMPANY', b'1'),
(8, '2026-12-08', '2026-12-08 13:15:00.000000', 'talent@hdfcbank.in', 'Siddharth Menon', 'hdfc@123', 'ROLE_COMPANY', b'1'),
(9, '2026-12-09', '2026-12-09 15:00:00.000000', 'careers@ciplalabs.in', 'Meera Gokhale', 'cipla@123', 'ROLE_COMPANY', b'1');

-- ==========================================
-- 2. CANDIDATES (candidate_id shares PK/FK with login_details.user_id 2..6)
-- ==========================================
INSERT INTO candidates (candidate_id, created_on, last_updated, address, dob, highest_qualification, linkedin_url, phone, status, total_experience_in_years) VALUES
(2, '2026-12-02', '2026-12-02 10:15:00.000000', 'Aundh, Pune, Maharashtra', '2001-08-21', 'B.Tech Computer Engineering', 'https://linkedin.com', '9765432101', b'1', 2),
(3, '2026-12-03', '2026-12-03 11:00:00.000000', 'Baner, Pune, Maharashtra', '2002-01-14', 'MCA', 'https://linkedin.com', '9850123456', b'1', 1),
(4, '2026-12-04', '2026-12-04 09:30:00.000000', 'Karad, Satara, Maharashtra', '2000-11-30', 'BE Information Technology', 'https://linkedin.com', '9123456780', b'1', 4),
(5, '2026-12-05', '2026-12-05 14:20:00.000000', 'Andheri West, Mumbai, Maharashtra', '1999-06-18', 'MBA Finance', 'https://linkedin.com', '9820112233', b'1', 3),
(6, '2026-12-06', '2026-12-06 16:45:00.000000', 'Kothrud, Pune, Maharashtra', '2001-03-09', 'M.Sc Biotechnology', 'https://linkedin.com', '9766998877', b'1', 2);

-- ==========================================
-- 3. COMPANIES (company_id shares PK/FK with login_details.user_id 7..9)
-- ==========================================
INSERT INTO companies (company_id, created_on, last_updated, company_name, industry, location, status) VALUES
(7, '2026-12-07', '2026-12-07 12:00:00.000000', 'Infosys BPM Pune', 'INFORMATION_TECHNOLOGY', 'Pune', b'1'),
(8, '2026-12-08', '2026-12-08 13:15:00.000000', 'HDFC FinTech Labs', 'BANKING', 'Mumbai', b'1'),
(9, '2026-12-09', '2026-12-09 15:00:00.000000', 'Cipla Clinical Research', 'PHARMACEUTICAL', 'Mumbai', b'1');

-- ==========================================
-- 4. SKILLS
-- ==========================================
INSERT INTO skills (skill_id, created_on, last_updated, category, skill_name) VALUES
(1, '2026-12-01', '2026-12-01 10:05:00.000000', 'Backend', 'Java'),
(2, '2026-12-01', '2026-12-01 10:05:00.000000', 'Backend', 'Spring Boot'),
(3, '2026-12-01', '2026-12-01 10:05:00.000000', 'Frontend', 'React'),
(4, '2026-12-01', '2026-12-01 10:05:00.000000', 'Database', 'MySQL'),
(5, '2026-12-01', '2026-12-01 10:05:00.000000', 'Cloud & DevOps', 'AWS'),
(6, '2026-12-01', '2026-12-01 10:05:00.000000', 'Finance', 'Financial Analysis'),
(7, '2026-12-01', '2026-12-01 10:05:00.000000', 'Data Science', 'Python'),
(8, '2026-12-01', '2026-12-01 10:05:00.000000', 'Healthcare', 'Clinical Research');

-- ==========================================
-- 5. JOBS (company_id references companies.company_id 7..9)
-- ==========================================
INSERT INTO jobs (job_id, created_on, last_updated, description, job_type, location, required_experience_in_years, salary, status, title, company_id) VALUES
(1, '2026-12-10', '2026-12-10 10:00:00.000000', 'Design and develop RESTful microservices using Java 21, Spring Boot, and MySQL.', 'FULL_TIME', 'Pune', 2, 1200000, 'AVAILABLE', 'Java Backend Developer', 7),
(2, '2026-12-11', '2026-12-11 11:30:00.000000', 'Build responsive candidate and recruiter web portals using React.', 'FULL_TIME', 'Pune', 1, 900000, 'AVAILABLE', 'Frontend React Engineer', 7),
(3, '2026-12-12', '2026-12-12 14:00:00.000000', 'Architect scalable cloud-native banking platforms on AWS using Java.', 'CONTRACT', 'Mumbai', 4, 1800000, 'AVAILABLE', 'Senior Cloud Architect', 8),
(4, '2026-12-13', '2026-12-13 15:45:00.000000', 'Analyze retail lending portfolios and build SQL credit risk models.', 'FULL_TIME', 'Mumbai', 3, 1450000, 'AVAILABLE', 'Senior Credit Risk Analyst', 8),
(5, '2026-12-14', '2026-12-14 16:30:00.000000', 'Manage Phase-III clinical trial datasets using Python and statistical tools.', 'PART_TIME', 'Mumbai', 2, 850000, 'UNAVAILABLE', 'Clinical Data Associate', 9);

-- ==========================================
-- 6. MY_JOB_SKILLS (Join Table)
-- ==========================================
INSERT INTO my_job_skills (job_id, skill_id) VALUES
(1, 1), (1, 2), (1, 4), -- Job 1: Java, Spring Boot, MySQL
(2, 3),                 -- Job 2: React
(3, 1), (3, 5),         -- Job 3: Java, AWS
(4, 6), (4, 4),         -- Job 4: Financial Analysis, MySQL
(5, 7), (5, 8);         -- Job 5: Python, Clinical Research

-- ==========================================
-- 7. JOB_APPLICATIONS (candidate_id references candidates.candidate_id 2..6)
-- ==========================================
INSERT INTO job_applications (application_id, application_date, last_updated, cover_letter, status, candidate_id, job_id) VALUES
(1, '2026-12-15', '2026-12-16 10:00:00.000000', '2+ years building Spring Boot and MySQL microservices.', 'SHORTLISTED', 2, 1),
(2, '2026-12-15', '2026-12-15 14:20:00.000000', 'Experienced in building clean, modern React frontends.', 'APPLIED', 3, 2),
(3, '2026-12-16', '2026-12-17 11:30:00.000000', '4 years architecting high-availability Java & AWS systems.', 'UNDER_REVIEW', 4, 3),
(4, '2026-12-16', '2026-12-18 09:45:00.000000', 'Strong background in credit risk modeling and MySQL reporting.', 'HIRED', 5, 4),
(5, '2026-12-17', '2026-12-17 16:00:00.000000', 'Hands-on experience with Python data pipelines for clinical trials.', 'REJECTED', 6, 5),
(6, '2026-12-18', '2026-12-18 12:15:00.000000', 'Full-stack Java developer interested in cloud architecture.', 'APPLIED', 2, 3);
