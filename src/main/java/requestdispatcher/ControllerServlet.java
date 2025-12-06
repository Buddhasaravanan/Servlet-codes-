package requestdispatcher;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;


public class ControllerServlet extends HttpServlet
{
		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{

		// Forward request to JSP
		RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
		rd.forward(request, response);
		
		
	}
}
