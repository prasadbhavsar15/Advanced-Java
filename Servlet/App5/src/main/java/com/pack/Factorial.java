package com.pack;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ms")
public class Factorial extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
	
	 int num = Integer.parseInt(req.getParameter("number"));
	 
	 int fact =1 ;
	 for (int i =1; i<=num ; i++)
	 {
		 fact = fact*i;
	 }
	 
	 pw.println("The Factoridal is :"+fact+"<br><br>");
	 req.getRequestDispatcher("index.html").include(req, res);
		
	}

}
