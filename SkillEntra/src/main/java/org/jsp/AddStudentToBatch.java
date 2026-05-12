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

@WebServlet("/addStudentToBatch")
public class AddStudentToBatch extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int studentid = Integer.parseInt(req.getParameter("studentid"));
		int batchid = Integer.parseInt(req.getParameter("batchid"));
		
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("insert into studentbatchtable values(?,?)");
			try {
				ps.setInt(1, studentid);
				ps.setInt(2, batchid);
				ps.executeUpdate();
				out.println("<h1>Student with Id :- "+studentid+" Added to Batch containing Batch-Id :- "+batchid+" Successfully...</h1>");
			} catch (Exception e) {
				// TODO: handle exception
				out.println("<h1>Invalid Data</h1>");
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
