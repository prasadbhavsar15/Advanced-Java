package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class User extends GenericServlet 
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String uname = req.getParameter("name");
		String pass = req.getParameter("password");
		
		if(pass.equalsIgnoreCase("javaisawesome")&& uname.equalsIgnoreCase("prasadbhavsar") )
		{
			pw.println("you "+uname+"did The Task!!!<br><br>");
		}
		else
		{			
			pw.println("Invalid Credentials!!<br><br>");
		}
	}
	

}
