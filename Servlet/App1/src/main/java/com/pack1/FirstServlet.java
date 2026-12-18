package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class FirstServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String name = req.getParameter("uname");
		String email = req.getParameter("umail");
		
		System.out.println("Name :"+name);
		System.out.println("Email :"+email);
		
		pw.println("<center>");
		pw.println("<h1>UserName :</h1>"+name+"<br><br>");
		pw.println("<h1>Email :</h1>"+email+"<br><br>");
		pw.println("</center>");
		
	}
	

}
