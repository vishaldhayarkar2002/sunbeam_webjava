###(demo08.jsp)
# create .jsp for Registeration(demo08.jsp) will all fields (type , name)  
# com.sunbeam.daos(Dao,UserDao,UserDaoImpl , com.sunbeam.pojos(User) , com.sunbeam.util(Dbutil) ) 
 # create the RegistrationBean.java ( com.sunbeam.beans) 
	private String fname, lname, email, passwd, birth;
	private String role;
	private boolean status, regStatus; ( getter , setter) 
        implement registerUser() method 
        use regStatus as to update 
  # Implement register.jsp 
	#jsp:useBean , jsp:setProperty 
        #call registerUser 
        #call getRegstatus using scriptlet 
  # Test 


---------------------------------------

###
 # create demo09.jsp login(form)
 # create the LoginBean
	private String email;
	private String passwd;
	private User user; ( getter , setter) 

 # implement authenticate() 
 # implement login.jsp(use EL) 
 # use bean and setproperty
 # create .jsp for Login ( login.jsp) 
 

### about jsp syntax .jsp cpy 
------------------------------------------------------------

====================================
Voting_jsp 
### 
  ## Implement LoginBean 
	private String email;
	private String passwd;
	private User user;
        implement authenticate() 
  ## index.jsp -- login and password -- > 
  ## implement login.jsp ( call authenticate() ) 
    	if failed -- href -> index.jsp   -- empty -- lb.user
	if role is admin --> redirect to result.jsp 
	if login success --> redirect to candlist.jsp 
       
      

### 
 ## create the page index.jsp (email ,password) 
    give link for newuser on index page (newuser.jsp)

 ## create the newuser.jsp ( form -- fname, lname, email, passwd, birth)(register)
	
 ## Implement RegistrationBean
    private String fname, lname, email, passwd, birth;
    private String role;
    private boolean status, regStatus; 
    implement registerUser() method (UserDao)s


 ## create register.jsp 
	  # use RegistrationBean
	  # set status and role ( value) 
	  # call registerUser
	  # use (In c:choose use c:when and c:otherwise only)
          if registeration success (call regStatus) - >
          if failed -> 
 ## TEST IT



### 
  ##Implement CandidateListBean
	private List<Candidate> candidateList;
	implement fetchCandidates() (candidateDao)

  ##Implement candlist.jsp (display all the candlist)
    ( call the method fetchCandidates)   
  ## use form tag , action -> Vote.jsp
     use c:for each ( var , items) , use inputtype = submit


### copy result.jsp 


### 	 
	## login.jsp -- add scope (session) (bean creation) (scope="session")
	## create bean of loginBean add scope (session) 
           call jsp:getProperty -- candlist ( use bean) 

###
  ##Implement VoteBean
    private int candidateId;
    private User user;
    private boolean status;	
    implement registerVote() (UserDao(update user) , CandidateDao(increment cand vote , update status (count) ) 

  ##Implement vote.jsp 	
	#setProp 
	# call register.vote() 
        

  ## Implement session in vote.jsp 
       <jsp:setProperty name="vb" property="user" value="${sessionScope.lb.user}"/>




