package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/createServlet")
public class CreateServlet extends HttpServlet{
	String tablename;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String role = req.getParameter("role");
		if(role.equals("trainer"))
		{
			tablename = "trainerdetails";
		}
		else if(role.equals("student"))
		{
			tablename = "studentdetails";
		}
		
		HttpSession s = req.getSession();
		s.setAttribute("tablename", tablename);
		resp.sendRedirect("CreateServlet.html");
	}
}
