package com.httpSession;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Servlet2")
public class Servlet2 extends HttpServlet {

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		try {
			HttpSession session = request.getSession(false);
			String name = (String) session.getAttribute("username");
			out.println("Welcome to the Servlet-2 , "+name);
		}
		catch(Exception e) {
			out.println("Session is expired !");
			response.sendRedirect("index.html");
		}
			
		
	}

}
