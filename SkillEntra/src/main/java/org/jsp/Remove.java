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

@WebServlet("/remove")
public class Remove extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession s = req.getSession();
		String tablename = (String)s.getAttribute("tablename");
		String col_id = (String)s.getAttribute("col_id");
		int id = Integer.parseInt(req.getParameter("id"));
			
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
				
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("delete from " + tablename + " where "+ col_id +" = ?");
			try {
				ps.setInt(1, id);
				ps.executeUpdate();
				out.println("<h1>Deleted Account Successfully</h1>");
			} catch (Exception e) {
				// TODO: handle exception
				out.println("<h1>Invalid Or Duplicate Data</h1>");
				e.printStackTrace();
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
