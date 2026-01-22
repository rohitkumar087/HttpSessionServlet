package com.httpSession;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Servlet1")
public class Servlet1 extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("uname");
		String password = request.getParameter("upassword");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		out.println("Welcome to the Servlet-1 , "+name);
		out.println("<br><a href='Servlet2'>Go To Next Servlet</a>");
		
		HttpSession session = request.getSession(true);
		session.setAttribute("username", name);
		session.setMaxInactiveInterval(10);
			
	}

}
