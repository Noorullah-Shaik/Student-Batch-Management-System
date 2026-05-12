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

@WebServlet("/viewAllBatches")
public class ViewAllBatches extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		PrintWriter out = resp.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//		
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
//			PreparedStatement ps = con.prepareStatement("select * from batchtable");
//			try {
//				ResultSet rs = ps.executeQuery();
//				if(rs.next())
//				{
//					out.println("<h1>Details of All the Batches </h1>");
//					out.println("<h3> ID :- " + rs.getInt(1) + "<br> Batch-Code :- " + rs.getString(2) + "<br> Subject :- " + rs.getString(3) + "<br> Classroom No :- " + rs.getInt(4) + "<br> Batch Starts At :- " + rs.getString(5) + "<br> Batch Ends At :- " + rs.getString(6) + "<br> Trainer-Id :- " + rs.getInt(7) +" </h3>");
//					while(rs.next())
//					{
//						out.println("<h3> ID :- " + rs.getInt(1) + "<br> Batch-Code :- " + rs.getString(2) + "<br> Subject :- " + rs.getString(3) + "<br> Classroom No :- " + rs.getInt(4) + "<br> Batch Starts At :- " + rs.getString(5) + "<br> Batch Ends At :- " + rs.getString(6) + "<br> Trainer-Id :- " + rs.getInt(7) +" </h3>");
//					}
//				}
//				else
//				{
//					out.println("<h1>No Batches Present</h1>");					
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

		out.println("<h1 style='text-align:center; color:#38bdf8;'>Details of All the Batches</h1>");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
			PreparedStatement ps = con.prepareStatement("select * from batchtable");

			try {
				ResultSet rs = ps.executeQuery();

				if (rs.next()) {

					// TABLE START
					out.println("<table style='width:90%; margin:auto; border-collapse:collapse; background:#1e293b; border-radius:10px; overflow:hidden;'>");

					// HEADER
					out.println("<tr style='background:#38bdf8; color:black;'>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>ID</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Batch Code</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Subject</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Classroom</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Start Time</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>End Time</th>");
					out.println("<th style='padding:12px; border:1px solid #ddd;'>Trainer ID</th>");
					out.println("</tr>");

					// FIRST ROW
					out.println("<tr style='text-align:center;'>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(1) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(2) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(3) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(4) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(5) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(6) + "</td>");
					out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(7) + "</td>");
					out.println("</tr>");

					// REMAINING ROWS
					while (rs.next()) {
						out.println("<tr style='text-align:center;'>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(1) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(2) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(3) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(4) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(5) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString(6) + "</td>");
						out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt(7) + "</td>");
						out.println("</tr>");
					}

					out.println("</table>");

				} else {
					out.println("<h2 style='text-align:center; color:red;'>No Batches Present</h2>");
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
