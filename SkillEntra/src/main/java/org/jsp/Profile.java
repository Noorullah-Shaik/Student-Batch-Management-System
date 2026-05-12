package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/profile")
public class Profile extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession s = req.getSession();
		int id = (int)(s.getAttribute("id"));
		String name = (String)s.getAttribute("name");
		Long contact = (Long)s.getAttribute("contact");
		String username = (String)s.getAttribute("username");
		String password = (String)s.getAttribute("password");

		PrintWriter out = resp.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//		
//		out.println("<h1>Profile</h1>");
//		out.println("ID :- " + id + "<br> Name :- " + name + "<br> Contact :- " + contact + "<br> Username :- " + username + "<br> Password :- " + password);
//		
//		out.println("</body>");
//		out.println("</html>");
		
		out.println("<html>");
		out.println("<body style='font-family: Arial, sans-serif; background: linear-gradient(to right, #74ebd5, #9face6); margin:0; padding:0;'>");

		out.println("<div style='width:400px; margin:80px auto; padding:25px; background:white; border-radius:10px; box-shadow:0 4px 10px rgba(0,0,0,0.2); text-align:left;'>");

		out.println("<h1 style='text-align:center; color:#333;'>Profile</h1>");

		out.println("<p style='font-size:16px; margin:10px 0;'><b>ID :</b> " + id + "</p>");
		out.println("<p style='font-size:16px; margin:10px 0;'><b>Name :</b> " + name + "</p>");
		out.println("<p style='font-size:16px; margin:10px 0;'><b>Contact :</b> " + contact + "</p>");
		out.println("<p style='font-size:16px; margin:10px 0;'><b>Username :</b> " + username + "</p>");
		out.println("<p style='font-size:16px; margin:10px 0;'><b>Password :</b> " + password + "</p>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
	}
}
