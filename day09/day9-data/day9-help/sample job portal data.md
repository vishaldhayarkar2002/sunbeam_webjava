-- 1. LOGIN_DETAILS (9 Users: 1 Admin, 5 Candidates, 3 Companies)
INSERT INTO login_details (user_id, created_on, last_updated, email, full_name, password, role, status) VALUES
(1, '2026-12-01', '2026-12-01 10:00:00.000000', 'admin@jobportal.com', 'System Admin', 'admin123', 'ROLE_ADMIN', b'1'),
(2, '2026-12-02', '2026-12-02 10:15:00.000000', 'aarav.sharma@email.com', 'Aarav Sharma', 'pass123', 'ROLE_CANDIDATE', b'1'),
(3, '2026-12-02', '2026-12-02 10:30:00.000000', 'priya.patel@email.com', 'Priya Patel', 'pass123', 'ROLE_CANDIDATE', b'1'),
(4, '2026-12-03', '2026-12-03 11:00:00.000000', 'rohan.deshmukh@email.com', 'Rohan Deshmukh', 'pass123', 'ROLE_CANDIDATE', b'1'),
(5, '2026-12-03', '2026-12-03 11:20:00.000000', 'sneha.iyer@email.com', 'Sneha Iyer', 'pass123', 'ROLE_CANDIDATE', b'1'),
(6, '2026-12-04', '2026-12-04 09:45:00.000000', 'vikram.joshi@email.com', 'Vikram Joshi', 'pass123', 'ROLE_CANDIDATE', b'1'),
(7, '2026-12-05', '2026-12-05 14:00:00.000000', 'hr@technova.in', 'TechNova HR', 'comp123', 'ROLE_COMPANY', b'1'),
(8, '2026-12-05', '2026-12-05 14:30:00.000000', 'careers@finbridge.in', 'FinBridge Talent', 'comp123', 'ROLE_COMPANY', b'1'),
(9, '2026-12-06', '2026-12-06 15:00:00.000000', 'jobs@medcareplus.in', 'MedCare Recruitment', 'comp123', 'ROLE_COMPANY', b'1');

-- 2. CANDIDATES (Linked to user_id 2 through 6)
INSERT INTO candidates (candidate_id, created_on, last_updated, address, dob, highest_qualification, linkedin_url, phone, status, total_experience_in_years, user_id) VALUES
(1, '2026-12-02', '2026-12-02 10:20:00.000000', 'Baner Road, Pune, Maharashtra', '1998-05-14', 'B.Tech in Computer Science', 'https://linkedin.com', '9876543210', b'1', 3, 2),
(2, '2026-12-02', '2026-12-02 10:35:00.000000', 'Andheri West, Mumbai, Maharashtra', '1999-08-22', 'MCA', 'https://linkedin.com', '9876543211', b'1', 2, 3),
(3, '2026-12-03', '2026-12-03 11:05:00.000000', 'Indiranagar, Bengaluru, Karnataka', '1996-11-10', 'M.Tech in Data Science', 'https://linkedin.com', '9876543212', b'1', 5, 4),
(4, '2026-12-03', '2026-12-03 11:25:00.000000', 'Hinjewadi Phase 1, Pune, Maharashtra', '2001-02-18', 'B.E. in Information Technology', 'https://linkedin.com', '9876543213', b'1', 1, 5),
(5, '2026-12-04', '2026-12-04 09:50:00.000000', 'Gachibowli, Hyderabad, Telangana', '1995-07-30', 'MBA in Finance', 'https://linkedin.com', '9876543214', b'1', 6, 6);

-- 3. COMPANIES (Linked to user_id 7 through 9)
INSERT INTO companies (company_id, created_on, last_updated, company_name, industry, location, status, user_id) VALUES
(1, '2026-12-05', '2026-12-05 14:10:00.000000', 'TechNova Solutions Pvt Ltd', 'INFORMATION_TECHNOLOGY', 'Pune', b'1', 7),
(2, '2026-12-05', '2026-12-05 14:40:00.000000', 'FinBridge Capital Services', 'BANKING', 'Mumbai', b'1', 8),
(3, '2026-12-06', '2026-12-06 15:10:00.000000', 'MedCare Plus Diagnostics', 'HEALTHCARE', 'Bengaluru', b'1', 9);

-- 4. SKILLS
INSERT INTO skills (skill_id, created_on, last_updated, category, skill_name) VALUES
(1, '2026-12-01', '2026-12-01 12:00:00.000000', 'Backend', 'Java'),
(2, '2026-12-01', '2026-12-01 12:00:00.000000', 'Framework', 'Spring Boot'),
(3, '2026-12-01', '2026-12-01 12:00:00.000000', 'Frontend', 'React'),
(4, '2026-12-01', '2026-12-01 12:00:00.000000', 'Database', 'MySQL'),
(5, '2026-12-01', '2026-12-01 12:00:00.000000', 'Cloud', 'AWS'),
(6, '2026-12-01', '2026-12-01 12:00:00.000000', 'Finance', 'Financial Modeling'),
(7, '2026-12-01', '2026-12-01 12:00:00.000000', 'Data Science', 'Python'),
(8, '2026-12-01', '2026-12-01 12:00:00.000000', 'Healthcare', 'Clinical Data Management');

-- 5. JOBS (Linked to company_id 1 through 3)
INSERT INTO jobs (job_id, created_on, last_updated, description, job_type, location, required_experience_in_years, salary, status, title, company_id) VALUES
(1, '2026-12-07', '2026-12-07 09:00:00.000000', 'Develop and maintain scalable microservices using Java, Spring Boot, and MySQL.', 'FULL_TIME', 'Pune', 2, 1200000, 'AVAILABLE', 'Java Backend Developer', 1),
(2, '2026-12-07', '2026-12-07 09:30:00.000000', 'Build responsive web interfaces using React and modern JavaScript.', 'FULL_TIME', 'Pune', 1, 850000, 'AVAILABLE', 'Frontend React Engineer', 1),
(3, '2026-12-08', '2026-12-08 10:00:00.000000', 'Analyze corporate credit portfolios and build financial risk models.', 'FULL_TIME', 'Mumbai', 4, 1800000, 'AVAILABLE', 'Senior Credit Risk Analyst', 2),
(4, '2026-12-09', '2026-12-09 11:00:00.000000', 'Manage clinical trial datasets and automate reporting pipelines in Python.', 'CONTRACT', 'Bengaluru', 3, 1400000, 'AVAILABLE', 'Clinical Data Analyst', 3),
(5, '2026-12-10', '2026-12-10 12:00:00.000000', 'Architect high-availability cloud infrastructure on AWS.', 'FULL_TIME', 'Pune', 5, 2200000, 'UNAVAILABLE', 'Cloud Solutions Architect', 1);

-- 6. MY_JOB_SKILLS (Join table mapping jobs to skills)
INSERT INTO my_job_skills (job_id, skill_id) VALUES
(1, 1),
(1, 2),
(1, 4),
(2, 3),
(3, 4),
(3, 6),
(4, 7),
(4, 8),
(5, 1),
(5, 5);

-- 7. JOB_APPLICATIONS (Unique pairs of job_id and candidate_id)
INSERT INTO job_applications (application_id, application_date, last_updated, cover_letter, status, candidate_id, job_id) VALUES
(1, '2026-12-11', '2026-12-12 10:00:00.000000', 'I have 3 years of hands-on experience building REST APIs with Spring Boot and MySQL.', 'SHORTLISTED', 1, 1),
(2, '2026-12-11', '2026-12-11 14:20:00.000000', 'Excited to contribute to TechNova frontend products using React.', 'UNDER_REVIEW', 2, 2),
(3, '2026-12-12', '2026-12-15 16:00:00.000000', 'Bringing 5 years of Python and analytics background to streamline clinical data workflows.', 'HIRED', 3, 4),
(4, '2026-12-13', '2026-12-13 09:45:00.000000', 'Looking to grow my frontend engineering career with your UI team.', 'APPLIED', 4, 2),
(5, '2026-12-14', '2026-12-16 11:30:00.000000', '6 years in banking and financial modeling, eager to join FinBridge.', 'SHORTLISTED', 5, 3),
(6, '2026-12-14', '2026-12-15 17:00:00.000000', 'Applying for backend role with strong Java fundamentals.', 'REJECTED', 4, 1);
