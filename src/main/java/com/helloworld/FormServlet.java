package com.helloworld;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;


public class FormServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		String name = request.getParameter("name");
		
		//set data for JSP
		
		request.setAttribute("username", name);
		
		//forward request to JSP
		
		RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
		rd.forward(request, response);
	}
}
