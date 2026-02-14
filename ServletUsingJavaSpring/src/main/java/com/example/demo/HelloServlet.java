package com.example.demo;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns="/hello")
public class HelloServlet  extends HttpServlet{
	
	protected void doGet(HttpServletRequest request,HttpServletResponse response) {
		
		try {
			response.getWriter().print("Hello from spring boot");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
