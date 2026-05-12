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
import javax.servlet.http.HttpSession;

@WebServlet("/studentportal")
public class StudentPortal extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession s = req.getSession();
		int id = (int)(s.getAttribute("id"));
		String name = (String)s.getAttribute("name");

//		PrintWriter out = resp.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//		out.println("<h1>StudentPortal</h1>");
//		out.println("<h1>Welcome "+name+"</h1>");
//		out.println("<a href='profile'><button>Profile</button></a>");
//		out.println("<a href='logout'><button>LogOut</button></a>");
//		out.println("<h1>Total Batches Attending</h1>");
//	
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
////			PreparedStatement ps = con.prepareStatement("select b.batchcode,b.subject from studentDetails s join studentbatchtable sb on s.student_id = sb.student_id join batchtable b on b.batchid = sb.batch_id where s.student_id = ?");
//			PreparedStatement ps = con.prepareStatement("select s.*,b.* from studentdetails s join studentbatchtable sb on s.student_id = sb.student_id join batchtable b on b.batchid = sb.batch_id where s.student_id = ?");
//			ps.setInt(1, id);
//			ResultSet rs = ps.executeQuery();
//			if(rs.next())
//			{
//				out.println("BatchCode :- "+rs.getString("batchcode")+",          Subject:-"+rs.getString("subject") + ",          <a><button>ViewMore</button></a><br><br>");
//				while(rs.next())
//				{
//					out.println("BatchCode :- "+rs.getString("batchcode") +",          Subject:-"+rs.getString("subject") + ",          <a><button>ViewMore</button></a><br><br>");
//				}
//			}
//			else
//			{
//				out.println("<h1>Currently No batches Attending</h1>");
//			}
//		}
//		catch (ClassNotFoundException | SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		
//		
//		out.println("</body>");
//		out.println("</html>");
		PrintWriter out = resp.getWriter();

		out.println("<html>");
		out.println("<body style='font-family:Arial; background:linear-gradient(to right,#74ebd5,#ACB6E5); text-align:center;'>");

		out.println("<div style='background:white; width:60%; margin:auto; margin-top:50px; padding:30px; border-radius:10px; box-shadow:0 0 15px rgba(0,0,0,0.2);'>");

		out.println("<h1 style='color:#333;'>StudentPortal</h1>");
		out.println("<h2 style='color:#555;'>Welcome " + name + "</h2>");

		out.println("<a href='profile'><button style='padding:10px 15px; margin:10px; border:none; border-radius:5px; background:#4CAF50; color:white; cursor:pointer;'>Profile</button></a>");

		out.println("<a href='logout'><button style='padding:10px 15px; margin:10px; border:none; border-radius:5px; background:#f44336; color:white; cursor:pointer;'>Logout</button></a>");

		out.println("<h2 style='margin-top:20px;'>Total Batches Attending</h2>");

		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection con = DriverManager.getConnection(
		        "jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");

		    PreparedStatement ps = con.prepareStatement(
		        "select s.*,b.* from studentdetails s " +
		        "join studentbatchtable sb on s.student_id = sb.student_id " +
		        "join batchtable b on b.batchid = sb.batch_id " +
		        "where s.student_id = ?");

		    ps.setInt(1, id);
		    ResultSet rs = ps.executeQuery();

		    if (rs.next()) {
		        out.println("<div style='margin-top:15px; padding:10px; border-bottom:1px solid #ddd;'>");
		        out.println("BatchCode :- " + rs.getString("batchcode") +
		                " , Subject :- " + rs.getString("subject") +
		                " , Class Room No:- " + rs.getInt("classroomno") + " , Class Starts At :- " + rs.getString("startingtime") + " , Class Ends At :- " + rs.getString("endingtime"));
		        out.println("</div>");

		        while (rs.next()) {
		            out.println("<div style='margin-top:15px; padding:10px; border-bottom:1px solid #ddd;'>");
			        out.println("BatchCode :- " + rs.getString("batchcode") +
			                " , Subject :- " + rs.getString("subject") +
			                " , Class Room No:- " + rs.getInt("classroomno") + " , Class Starts At :- " + rs.getString("startingtime") + " , Class Ends At :- " + rs.getString("endingtime"));
		            out.println("</div>");
		        }
		    } else {
		        out.println("<h3 style='color:red;'>Currently No batches Attending</h3>");
		    }

		} catch (ClassNotFoundException | SQLException e) {
		    e.printStackTrace();
		}

		out.println("</div>");
		out.println("</body>");
		out.println("</html>");
	}
}
