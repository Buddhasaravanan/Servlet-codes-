package com.helloworld;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.PrintWriter;

public class IncludeServlet extends HttpServlet
{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		//include header
		
		RequestDispatcher rd1 = request.getRequestDispatcher("header.jsp");
		rd1.include(request, response);
		
		//main content written by Servlet
		
		out.println("<h2>This Content is from Servlet</h2>");
		out.println("<p>include() method is used for inserting jsp output here. </p>");
		
		//include footer
		
		RequestDispatcher rd2 = request.getRequestDispatcher("footer.jsp");
		rd2.include(request, response);
		
		
	}
}
