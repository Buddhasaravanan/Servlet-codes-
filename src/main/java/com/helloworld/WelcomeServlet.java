package com.helloworld;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class WelcomeServlet extends HttpServlet
{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		//step 1: Getting data from request
		
		String name = request.getParameter("userName");
		
		//step2: settting response type
		
		response.setContentType("text/html");
		
		//step3: Sending output to browser
		
		PrintWriter out = response.getWriter();
		
		out.println("<h1>Welcome " + name + "</h1>");
	}
	
}
