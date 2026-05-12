package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/createNewBatch")
public class CreateNewBatch extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int batchid = Integer.parseInt(req.getParameter("id"));
		String batchcode = req.getParameter("batchcode");
		String subject = req.getParameter("subject");
		int classroomno = Integer.parseInt(req.getParameter("classroomno"));
		String start = req.getParameter("start");
		String end = req.getParameter("end");
		int trainerid = Integer.parseInt(req.getParameter("trainerid"));
		
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("insert into batchtable values(?,?,?,?,?,?,?)");
			try {
				ps.setInt(1, batchid);
				ps.setString(2, batchcode);
				ps.setString(3, subject);
				ps.setInt(4, classroomno);
				ps.setString(5, start);
				ps.setString(6, end);
				ps.setInt(7, trainerid);
				ps.executeUpdate();
				out.println("<h1>New Batch Added Successfully...</h1>");
			} catch (Exception e) {
				// TODO: handle exception
				out.println("<h1>Invalid Data or Duplicate Data</h1>");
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
