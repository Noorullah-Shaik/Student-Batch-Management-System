package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/update")
public class Update extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession s = req.getSession();
		String tablename = (String)s.getAttribute("tablename");
		String col_id = (String)s.getAttribute("col_id");
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		long contact = Long.parseLong(req.getParameter("contact"));
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("update " + tablename + " set name = ?,contact = ?,username = ?,password = ? where " + col_id + " = ?");
			try {
				ps.setString(1, name);
				ps.setLong(2, contact);
				ps.setString(3, username);
				ps.setString(4, password);
				ps.setInt(5, id);
				ps.executeUpdate();
				out.println("<h1>Updated Account Successfully</h1>");
			} catch (Exception e) {
				// TODO: handle exception
				out.println("<h1>Invalid Data</h1>");
				e.printStackTrace();
			}
		}
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
