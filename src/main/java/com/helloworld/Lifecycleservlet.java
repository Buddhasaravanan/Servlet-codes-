package com.helloworld;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


//@WebServlet("/life")
public class Lifecycleservlet extends HttpServlet 
{
	// Initialization method init()
	public void init() throws ServletException 
	{
		System.out.println("Servlet is being initialized (init() method called)");
	}
	
	// Service method to handle requests service()
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		System.out.println("Service method called to handle request (service() method called)");
		
		super.service(request, response); // Call the parent service method to handle GET/POST
		
	}
	
	// Handling GET requests doGet()
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("<h2>Welcome This is doGet() method Response</h2>");
		System.out.println("doGet() method executed, its called from service");
	}
	
	// Destruction method destroy()
	public void destroy()
	{
		System.out.println("Servlet is being destroyed (destroy() method called)");
	}
	
}
