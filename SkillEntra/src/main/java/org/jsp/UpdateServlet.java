package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/updateServlet")
public class UpdateServlet extends HttpServlet{
	String col_id ;
	String tablename;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String role = req.getParameter("role");
		if(role.equals("hr"))
		{
			tablename = "hrdetails";
			col_id = "hr_id";
		}
		else if(role.equals("trainer"))
		{
			tablename = "trainerdetails";
			col_id = "trainer_id";
		}
		else if(role.equals("student"))
		{
			tablename = "studentdetails";
			col_id = "student_id";
		}
		
		HttpSession s = req.getSession();
		s.setAttribute("tablename", tablename);
		s.setAttribute("col_id", col_id);
		
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body style='font-family: Arial, sans-serif; background: linear-gradient(to right, #74ebd5, #ACB6E5); margin:0; padding:0;'>");

		out.println("<div style='width: 380px; margin: 80px auto; padding: 30px; background-color: white; border-radius: 10px; box-shadow: 0px 4px 15px rgba(0,0,0,0.2); text-align: center;'>");

		out.println("<h1 style='font-size: 20px; margin-bottom: 15px; color: #333;'>Enter the ID to Update Account</h1>");

		out.println("<form action='update' method='get'>"

		        + "<input type='text' name='id' placeholder='Enter the ID' required "
		        + "style='width: 90%; padding: 10px; border: 1px solid #ccc; border-radius: 5px; margin-bottom: 20px; font-size: 14px;'>"

		        + "<h1 style='font-size: 18px; margin: 20px 0 10px; color: #444;'>Enter Details to Update</h1>"

		        + "<input type='text' name='name' placeholder='Enter Name' required "
		        + "style='width: 90%; padding: 10px; border: 1px solid #ccc; border-radius: 5px; margin-bottom: 15px; font-size: 14px;'>"

		        + "<input type='text' name='contact' placeholder='Enter Contact' required "
		        + "style='width: 90%; padding: 10px; border: 1px solid #ccc; border-radius: 5px; margin-bottom: 15px; font-size: 14px;'>"

		        + "<input type='text' name='username' placeholder='Enter UserName' required "
		        + "style='width: 90%; padding: 10px; border: 1px solid #ccc; border-radius: 5px; margin-bottom: 15px; font-size: 14px;'>"

		        + "<input type='password' name='password' placeholder='Enter Password' required "
		        + "style='width: 90%; padding: 10px; border: 1px solid #ccc; border-radius: 5px; margin-bottom: 20px; font-size: 14px;'>"

		        + "<button style='padding: 10px 20px; background-color: #5c67f2; color: white; border: none; border-radius: 5px; font-size: 14px; cursor: pointer;'>Submit</button>"

		        + "</form>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
		
	}
}
