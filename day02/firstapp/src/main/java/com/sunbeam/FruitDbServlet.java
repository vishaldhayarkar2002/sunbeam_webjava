package com.sunbeam;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/fruitdb" , initParams = {
		@WebInitParam(name = "db.driver" , value = "com.mysql.cj.jdbc.Driver"),
		@WebInitParam(name = "db.url" , value = "jdbc:mysql://localhost:3306/test"),
		@WebInitParam(name = "db.user" , value = "root"),
		@WebInitParam(name = "db.passwd" , value = "manager"),
		@WebInitParam(name = "theme" , value = "red")
		
	},
	loadOnStartup = 1

	 
)
public class FruitDbServlet extends  HttpServlet {
	private Connection con; 
	private PreparedStatement stmt; 
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		System.out.println("FruitdbServlet.init() called");
		super.init(config);
		String DB_DRIVER = config.getInitParameter("db.driver");  
		String DB_URL = config.getInitParameter("db.url");  
		String DB_USER = config.getInitParameter("db.user"); 
		String DB_PASSWD = config.getInitParameter("db.passwd"); 
		try {
			//load the driver 
			Class.forName(DB_DRIVER); 
			//open the connection 
			con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD); 
			//prepare statement 
			String sql = "INSERT INTO fruits(fruit) VALUES(?)"; 
			stmt = con.prepareStatement(sql); 
			
 		} catch (Exception e) {
			e.printStackTrace();
			throw new ServletException(e); //Exception chaining 
		}
	}
	@Override
	public void destroy() {
		System.out.println("FruitDbServlet.destroy() called.");
		super.destroy();
		try {
			stmt.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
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
		System.out.println("FruitDbServlet.service() called.");
		int count = 0; 
		String fruit = req.getParameter("fruit"); 
		try {
			stmt.setString(1, fruit);
			count = stmt.executeUpdate();  
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter(); 
		out.println("<html>");
		out.println("<head>");
		out.println("<title>FruitDb Servlet</title>");
		out.println("</head>");
		String color = this.getInitParameter("theme"); 
		out.printf("<body bgcolor = '%s'>\n",color);
		out.println("<h2>FruitDb Servlet</h2>");
		out.println("<h3>" + req.getMethod()  + "Request</h2>");
		out.println("<h3>Fruit Added in Db" + count +"</h3>"); 
		out.println("</body>");
		out.println("</html>");
	}
}
