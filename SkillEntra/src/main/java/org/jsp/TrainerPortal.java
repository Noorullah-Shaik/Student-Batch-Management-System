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

@WebServlet("/trainerportal")
public class TrainerPortal extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession s = req.getSession();
		int id = (int)(s.getAttribute("id"));
		String name = (String)s.getAttribute("name");
		
		PrintWriter out = resp.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//		out.println("<h1>TrainerPortal</h1>");
//		out.println("<h1>Welcome "+name+"</h1>");
//		out.println("<a href='profile'><button>Profile</button></a>");
//		out.println("<a href='logout'><button>LogOut</button></a>");
//		out.println("<h1>Total Batches</h1>");
//
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");
//			PreparedStatement ps = con.prepareStatement("select b.* from batchtable b where b.trainer_id = ?");
//			ps.setInt(1, id);
//			ResultSet rs = ps.executeQuery();
//			if(rs.next())
//			{
//				out.println("Batch-ID :- " + rs.getInt(1) + " Batch-Code :- " + rs.getString(2) + " Subject :- " + rs.getString(3) + " ClassRoom No :- " + rs.getInt(4) + " Starting-Time :- " + rs.getString(5) + " Endinig-Time :- " + rs.getString(6) + "Trainer-ID :- " + rs.getInt(7) + "<br><br>");;
//				while(rs.next())
//				{
//					out.println("Batch-ID :- " + rs.getInt(1) + " Batch-Code :- " + rs.getString(2) + " Subject :- " + rs.getString(3) + " ClassRoom No :- " + rs.getInt(4) + " Starting-Time :- " + rs.getString(5) + " Endinig-Time :- " + rs.getString(6) + "Trainer-ID :- " + rs.getInt(7) + "<br><br>");;
//				}
//			}
//			else
//			{
//				out.println("<h1>Currently No batches Teaching</h1>");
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
		out.println("<body style='font-family:Arial; background:linear-gradient(to right,#74ebd5,#ACB6E5); text-align:center;'>");

		out.println("<div style='background:white; width:70%; margin:auto; margin-top:50px; padding:30px; border-radius:10px; box-shadow:0 0 15px rgba(0,0,0,0.2);'>");

		out.println("<h1 style='color:#333;'>TrainerPortal</h1>");
		out.println("<h2 style='color:#555;'>Welcome " + name + "</h2>");

		out.println("<a href='profile'><button style='padding:10px 15px; margin:10px; border:none; border-radius:5px; background:#4CAF50; color:white; cursor:pointer;'>Profile</button></a>");

		out.println("<a href='logout'><button style='padding:10px 15px; margin:10px; border:none; border-radius:5px; background:#f44336; color:white; cursor:pointer;'>Logout</button></a>");

		out.println("<h2 style='margin-top:20px;'>Total Batches</h2>");

		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection con = DriverManager.getConnection(
		        "jdbc:mysql://localhost:3306/skill_entra_project", "root", "root");

		    PreparedStatement ps = con.prepareStatement(
		        "select b.* from batchtable b where b.trainer_id = ?");
		    ps.setInt(1, id);

		    ResultSet rs = ps.executeQuery();

		    if (rs.next()) {

		        out.println("<div style='margin-top:15px; padding:15px; border-bottom:1px solid #ddd; text-align:left;'>");
		        out.println("<b>Batch-ID :</b> " + rs.getInt(1) +
		                " | <b>Batch-Code :</b> " + rs.getString(2) +
		                " | <b>Subject :</b> " + rs.getString(3) +
		                " | <b>ClassRoom :</b> " + rs.getInt(4) +
		                " | <b>Start :</b> " + rs.getString(5) +
		                " | <b>End :</b> " + rs.getString(6) +
		                " | <b>Trainer-ID :</b> " + rs.getInt(7));
		        out.println("</div>");

		        while (rs.next()) {
		            out.println("<div style='margin-top:15px; padding:15px; border-bottom:1px solid #ddd; text-align:left;'>");
		            out.println("<b>Batch-ID :</b> " + rs.getInt(1) +
		                    " | <b>Batch-Code :</b> " + rs.getString(2) +
		                    " | <b>Subject :</b> " + rs.getString(3) +
		                    " | <b>ClassRoom :</b> " + rs.getInt(4) +
		                    " | <b>Start :</b> " + rs.getString(5) +
		                    " | <b>End :</b> " + rs.getString(6) +
		                    " | <b>Trainer-ID :</b> " + rs.getInt(7));
		            out.println("</div>");
		        }

		    } else {
		        out.println("<h3 style='color:red;'>Currently No batches Teaching</h3>");
		    }

		} catch (ClassNotFoundException | SQLException e) {
		    e.printStackTrace();
		}

		out.println("</div>");
		out.println("</body>");
		out.println("</html>");
	}
}
