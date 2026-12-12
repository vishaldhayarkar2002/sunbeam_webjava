#delete candidate Servlet (add ) 
   - RequestDispatcher rd = req.getRequestDispatcher("result");
     ServletContext ctx = req.getServletContext();
     RequestDispatcher rd = ctx.getRequestDispatcher("/result");
     //RequestDispatcher rd = req.getRequestDispatcher("result");

------------------------------------------------------------------------
#// get announcement from servlet context and display it.(be-cookies)
   #candidateList 

-----------------------------------------------------------------------------

<context-param>
		<param-name>appTitle</param-name>
		<param-value>Bharat Voting System</param-value>
	</context-param>
	<context-param>
		<param-name>theme</param-name>
		<param-value>pink</param-value>
	</context-param>
-----------------------------------------------------------------------------
#add context-param in web.xml 
 - getServlet context , use getinitParameter() 
 - use ServletContext   
    #get servletcontext ( req.getServ) 
    #call getinitparam on app and print it 
 ( getServlet Context in title and print it)(candlist , loginServlet ,logout,Result,Vote)  




-------------------------------------------------------------------------------------
#out.printf("<a href='editcand?candid=%d'><img src='images/edit.png' alt='Edit' height='25px'></a>\n", cand.getId());
ResultServlet 

------------------------------------------------------------------------------------------

#EditCandidateServlet - show the data ( use the candDao -- findByid) (get method)
  - // get candidate id (from query string)
  - // find candidate in database

resp.setContentType("text/html");
PrintWriter out = resp.getWriter();
out.println("<html>");
out.println("<head>");
out.println("<title>Edit</title>");
out.println("</head>");
out.println("<body>");
		

// GET - INIT parameters 

out.println("<h2>Edit Candidate</h2>");

// get username from cookie and display it


// show candidate info in html form
out.println("<form method='post' action='editcand'>");
out.printf("Id: <input type='text' name='id' value='%d' readonly/> <br/>\n", cand.getId());
out.printf("Name: <input type='text' name='name' value='%s'/> <br/>\n", cand.getName());
out.printf("Party: <input type='text' name='party' value='%s'/> <br/>\n", cand.getParty());
out.printf("Votes: <input type='text' name='votes' value='%d' readonly/> <br/>\n", cand.getVotes());
out.println("<input type='submit' value='Update Candidate'/>");
out.println("</form>");
		
out.println("<a href='result'>Back</a>");
out.println("</body>");
out.println("</html>");

-------------------------------------------------------------------------------------------

#EditCandidateServlet
update code (post method)
 #get candidate details from submitted form - req params ( id , name ,party , votes) (String to int) (getparam) 
 #update candidate in database ( excp chain) (Use canddao) 
 #go to resultServlet 

-------------------------------------------------------------------------------------

#EditCandidateServlet 
out.printf("<input type='hidden' name='id' value='%d' readonly/> <br/>\n", cand.getId());
//hidden form field 
