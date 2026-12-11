##ResultServlet
# login Servlet -- if role admin go to resultServlet  
# Create the resultServlet
# - use CandidateDao -- call method findall 

====================================================================
## RequestDispatched instead resp.sendRedirect(login Servlet) -- ResultServlet 

=======================================================
##  cookie 
## loginServlet -- create the cookie and send back to the client( login succesf) 
## candidateList -- cookie (body , candidate) 
#  ResultServlet -- access the cookie (Candidates , result)

==========================================================

## logout Servlet -- Destroying the cookie 

============================================
Creating the session 
## loginServlet -- Create session using getSession
## create the VoteServlet
    # get the session (req) 
    # get current user from session
    
## logoutServlet -- Destroy the session -- 
=======================================

## session config
<session-config>
  	<session-timeout>30</session-timeout>
  	<cookie-config>
  		<name>SID</name>
  	</cookie-config>
  	<tracking-mode>COOKIE</tracking-mode>
</session-config>

===========================================

## DeleteCandidateServlet
   
   #ResultServlet
   out.println("<td>");
   out.printf("<a href='delcand?candid=%d'><img src='images/delete.png' alt='Delete' height='25px'></a>\n", cand.getId());	
   out.println("</td>");

## DeleteCandidateServlet
    #getParameter - 
    #use CandDao 
    #go to resultServlet 
    
===========================================================
// create deleted msg and add to current req
###DeleteMessage using requestAttribute 
  ##DeleteCandidateServlet  
     
===================================================

## create announcement servlet -- 
   #get announcement from prev page
   #store announcement in servlet context -- attribute	
   #// go to result servlet 

## access servletcontext 
// get announcement from servlet context and display it.-- candlist servlet 

======================================================================== 
