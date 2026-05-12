package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mysql.cj.Session;

@WebServlet("/login")
public class Login extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String role = req.getParameter("role");
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("select * from " + role + " where username = ?");
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				String db_password = rs.getString("password");
				if(db_password.equals(password))
				{
					out.println("<h1 id='error_heading'>Login Succesful</h1>");	
					HttpSession s = req.getSession();
					s.setAttribute("id", rs.getInt(1));
					s.setAttribute("name", rs.getString(2));
					s.setAttribute("contact", rs.getLong(3));
					s.setAttribute("username", rs.getString(4));
					s.setAttribute("password", rs.getString(5));
					if(role.equals("admindetails"))
					{
						resp.sendRedirect("AdminPortal.html");
					}
					else if(role.equals("studentdetails"))
					{
//						RequestDispatcher dispatcher = req.getRequestDispatcher("studentportal");
//						dispatcher.forward(req, resp);
						resp.sendRedirect("studentportal");
					}
					else if(role.equals("trainerdetails"))
					{
//						RequestDispatcher dispatcher = req.getRequestDispatcher("trainerportal");
//						dispatcher.forward(req, resp);
						resp.sendRedirect("trainerportal");
					}
				}
				else
				{
					RequestDispatcher dispatcher = req.getRequestDispatcher("Login.html");
					out.println("<h1 id='error_heading'>Entered password is In-Correct...</h1>");					
					dispatcher.include(req, resp);
				}
			}
			else
			{
				RequestDispatcher dispatcher = req.getRequestDispatcher("Login.html");
				out.println("<h1 id='error_heading'>No User Found</h1>");
				dispatcher.include(req, resp);
			}
		} 
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		out.println("</body>");
		out.println("</html>");
	}
}
