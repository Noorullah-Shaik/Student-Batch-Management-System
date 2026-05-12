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

@WebServlet("/searchByBatchCode")
public class SearchByBatchCode extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String batchcode = req.getParameter("batchcode");
		boolean headerPrinted = false;
		
		PrintWriter out = resp.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//												
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
//			PreparedStatement ps = con.prepareStatement("select b.*,t.name as trainer_name,s.name as student_name from batchtable b join trainerdetails t "
//					+ "on t.trainer_id = b.trainer_id join studentbatchtable sb on b.batchid = sb.batch_id "
//					+ "join studentdetails s on s.student_id = sb.student_id where b.batchcode = ?;");
//			try {
//				ps.setString(1, batchcode);
//				ResultSet rs = ps.executeQuery();
//				if(rs.next())
//				{
//					while(rs.next())
//					{
//						if(!headerPrinted)
//						{
//							out.println("<h1>Batch Details</h1>");
//							out.println("<h2>Batch-Id :- "+rs.getInt("batchid")+" Batch-Code :- "+rs.getString("batchcode")+""
//									+ " Subject :- "+rs.getString("subject")+" Class Starts At :- "+rs.getString("startingtime")+""
//									+ " Class Ends At :- "+rs.getString("endingtime")+" ClassRoom Number :- "+rs.getInt("classroomno")+""
//									+ " Trainer-Id :- "+rs.getInt("trainer_id")+" Trainer Name :- "+rs.getString("trainer_name")+"</h2>");
//							out.println("<br><br><br>");
//							headerPrinted = true;
//							out.println("<h1>Students Attending this Batch :- </h1>");
//						}
//						out.println("<h2> - "+rs.getString("student_name")+"</h2>");
//					}
//				}
//				else
//				{
//					out.println("<h1>No Batch Present with Batch Code :-  "+batchcode+"</h1>");					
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
		out.println("<html>");
		out.println("<body style='font-family: Arial, sans-serif; background:#f4f6f9; margin:0;'>");

		out.println("<div style='width:80%; margin:40px auto; padding:25px; background:#ffffff; border-radius:10px; box-shadow:0 4px 12px rgba(0,0,0,0.1);'>");

		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
		    PreparedStatement ps = con.prepareStatement(
		        "select b.*,t.name as trainer_name,s.name as student_name from batchtable b join trainerdetails t "
		        + "on t.trainer_id = b.trainer_id join studentbatchtable sb on b.batchid = sb.batch_id "
		        + "join studentdetails s on s.student_id = sb.student_id where b.batchcode = ?;"
		    );

		    try {
		        ps.setString(1, batchcode);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {

		            // Print header using first row
		            if (!headerPrinted) {
		                out.println("<h1 style='text-align:center; color:#333;'>Batch Details</h1>");

		                out.println("<div style='background:#eef2ff; padding:15px; border-radius:8px; margin-bottom:20px;'>");
		                out.println("<p><b>Batch ID:</b> " + rs.getInt("batchid") + "</p>");
		                out.println("<p><b>Batch Code:</b> " + rs.getString("batchcode") + "</p>");
		                out.println("<p><b>Subject:</b> " + rs.getString("subject") + "</p>");
		                out.println("<p><b>Start Time:</b> " + rs.getString("startingtime") + "</p>");
		                out.println("<p><b>End Time:</b> " + rs.getString("endingtime") + "</p>");
		                out.println("<p><b>Classroom No:</b> " + rs.getInt("classroomno") + "</p>");
		                out.println("<p><b>Trainer ID:</b> " + rs.getInt("trainer_id") + "</p>");
		                out.println("<p><b>Trainer Name:</b> " + rs.getString("trainer_name") + "</p>");
		                out.println("</div>");

		                out.println("<h2 style='color:#444; border-bottom:2px solid #ddd; padding-bottom:5px;'>Students Attending this Batch</h2>");
		                headerPrinted = true;
		            }

		            // Print first student
		            out.println("<p style='margin:8px 0; padding:8px; background:#f9fafc; border-radius:5px;'>- "
		                    + rs.getString("student_name") + "</p>");

		            // Remaining students
		            while (rs.next()) {
		                out.println("<p style='margin:8px 0; padding:8px; background:#f9fafc; border-radius:5px;'>- "
		                        + rs.getString("student_name") + "</p>");
		            }

		        }
		        else {
		            out.println("<h2 style='color:red; text-align:center;'>No Batch Present with Batch Code: " + batchcode + "</h2>");
		        }

		    } 
		    catch (Exception e) {
		        out.println("<h2 style='color:red; text-align:center;'>Invalid Data</h2>");
		    }

		} catch (ClassNotFoundException | SQLException e) {
		    e.printStackTrace();
		}

		out.println("</div>");
		out.println("</body>");
		out.println("</html>");

	}
}
