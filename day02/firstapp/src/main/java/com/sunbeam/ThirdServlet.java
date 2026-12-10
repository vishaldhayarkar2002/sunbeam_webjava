package com.sunbeam;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/third")
public class ThirdServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		processRequest(req, resp);
	}
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter(); 
		String fruit = req.getParameter("fruit");  
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Second Servlet</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>Third Servlet</h2>");
		out.println("<h3>" + req.getMethod()  + "Request</h2>");
		out.println("<h3> Sweet " + fruit +"</h3>"); 
		out.println("</body>");
		out.println("</html>");
	}
}
