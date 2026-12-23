Lab Sequence

1. Copy and import 
users_backend as existing Maven Project
Force update & maven build - clean compile

2. Revise through code walk-through.

3. Complete CRUD endpoints

3.1 Update user details
Desc - Get User details by id
Method - GET
Request - user id (path variable)
Successful resp - SC 200 + LoginDetails (entity)
Error resp - SC 404 , error message - user id invalid 

3.2 Update user details (full name , password)
Desc - Update User details by id
Method - PUT | PATCH
Request - user id (path variable) + request body (full name , password)
Successful resp - SC 200 + Message
Error resp - SC 404 , error message - user id invalid 


4. Hard delete user details
Desc - Hard delete  User details by id
Method - DELETE
Request - user id (path variable)
Successful resp - SC 200 
Error resp - SC 404 , error message - user id invalid 











1. LoginDetailsRepo
- findById
2. Service







4. Discuss practice lab exam question