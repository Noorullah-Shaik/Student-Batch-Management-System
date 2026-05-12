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

@WebServlet("/viewAll")
public class ViewAll extends HttpServlet{
	String name;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String tableName = req.getParameter("tableName");
		
		if(tableName.equals("studentdetails"))
		{
			name = "Students";
		}
		else if(tableName.equals("trainerdetails"))
		{
			name = "Trainers";
		}
		
//		PrintWriter out = resp.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//		
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
//			PreparedStatement ps = con.prepareStatement("select * from " + tableName);
//			try {
//				ResultSet rs = ps.executeQuery();
//				if(rs.next())
//				{
//					out.println("<h1>Details of All "+ name + "</h1>");
//					out.println("<h3> ID :- " + rs.getInt(1) + "<br> Name :- " + rs.getString(2) + "<br> Contact :- " + rs.getLong(3) + "<br> Username :- " + rs.getString(4) + " </h3>");
//					while(rs.next())
//					{
//						out.println("<h3> ID :- " + rs.getInt(1) + "<br> Name :- " + rs.getString(2) + "<br> Contact :- " + rs.getLong(3) + "<br> Username :- " + rs.getString(4) + " </h3>");
//					}
//				}
//				else
//				{
//					out.println("<h1>No "+name+" Present</h1>");					
//				}
//			} catch (Exception e) {
//				// TODO: handle exception
//				out.println("<h1>Invalid Data</h1>");
//			}
//		} 
//		catch (ClassNotFoundException | SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		out.println("</body>");
//		out.println("</html>");
		
		PrintWriter out = resp.getWriter();

		out.println("<html>");
		out.println("<body style='font-family:Arial; background:#0f172a; color:white; padding:20px;'>");

		out.println("<h1 style='text-align:center; color:#38bdf8;'>Details of All " + name + "</h1>");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("select * from " + tableName);

			try {
				ResultSet rs = ps.executeQuery();

				if (rs.next()) {

					// TABLE START
					out.println("<table style='width:80%; margin:auto; border-collapse:collapse; background:#1e293b; border-radius:10px; overflow:hidden;'>");

					// HEADER ROW
					out.println("<tr style='background:#38bdf8; color:black;'>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>ID</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Name</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Contact</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Username</th>");
					out.println("</tr>");

					// FIRST ROW
					out.println("<tr style='text-align:center;'>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(1) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(2) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getLong(3) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(4) + "</td>");
					out.println("</tr>");

					// REMAINING ROWS
					while (rs.next()) {
						out.println("<tr style='text-align:center;'>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(1) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(2) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getLong(3) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(4) + "</td>");
						out.println("</tr>");
					}

					out.println("</table>");

				} else {
					out.println("<h2 style='text-align:center; color:red;'>No " + name + " Present</h2>");
				}

			} catch (Exception e) {
				out.println("<h2 style='text-align:center; color:red;'>Invalid Data</h2>");
			}

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

		out.println("</body>");
		out.println("</html>");
	}
}
