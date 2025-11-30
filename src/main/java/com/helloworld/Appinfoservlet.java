package com.helloworld;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;


public class Appinfoservlet extends HttpServlet
{
	String websitename, developeremail;
	
	// Initialization method init()
	public void init() throws ServletException
	{
		ServletContext context = getServletContext();
		
		websitename = context.getInitParameter("websitename");
		developeremail = context.getInitParameter("developeremail");
		
	}
	
	// Handling GET requests doGet()
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		out.println("<h2>Website Name: " + websitename + "<br>");
		out.println("Developer Email: " + developeremail + "<br> </h2>");
	}
}
