package com.helloworld;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;



public class Loginservletexample extends HttpServlet 
{
	String dbUser, dbPass;
	
	// Initialization method init()
	public void init() throws ServletException
	{
		//reading values from servlet config
		ServletConfig config = getServletConfig();
		
		dbUser = config.getInitParameter("dbUser");
		dbPass = config.getInitParameter("dbPass");
		
	}
	
	// Handling GET requests doGet()
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		out.println("<h2>DB User: " + dbUser + "<br>");
		out.println("DB Pass: " + dbPass + "<br> </h2>");
	}
}
