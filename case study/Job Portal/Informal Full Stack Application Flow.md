For Job Portal Full Stack Application 
Flow
1. Company registration
 Front end sends
 - login details + company details
 2. Candidate Registration
 Front end sends
 - login details + candidate details
 3. Common sign in form for candidate | company | admin
 Front end sends
 - email & password
 4. Any user (candidate | company | admin) logs in successfully
 - using LoginDetails entity
 (JPQL - select l from LoginDetails l where l.email=:em and l.password=:pass)
 -In case of success ,  backend sends instead of complete LoginDetails (entity), it's customized view -> DTO(record | class)- excluding the password
 5. Front end checks the role & accordingly navigates(useNavigate) the client -> Candidate Dash board
 6. On Candidate Dash board
 - Candidate Profile
 - Applied Jobs (list)
 - Available jobs (not yet applied) list - with Apply Button
 7. When candidate clicks on Apply button
 - Form - cover letter
 8. Front end makes a call to backend
 - candidate id , job id , cover letter
 - in case of success 
  - in DB a record should be inserted in job_applications table , linked with jobs & candidates