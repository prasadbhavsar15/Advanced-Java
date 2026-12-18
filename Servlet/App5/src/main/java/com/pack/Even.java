package com.pack;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ps")
public class Even extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
	
	 int num = Integer.parseInt(req.getParameter("number"));
	 
	 if (num % 2==0)
	 {
		 pw.println("The Number is :"+num+" Even Number<br><br>");
		 
	 }
	 else
	 {
		 pw.println("The Number is :"+num+" Not Even Number<br><br>");		 
	 }
	 
	 req.getRequestDispatcher("index.html").include(req, res);
		
	}

}