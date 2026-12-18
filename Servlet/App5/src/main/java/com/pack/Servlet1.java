package com.pack;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class Servlet1 extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		String val = req.getParameter("choice");
		if(val.equals("Get Factorial"))
		{
			RequestDispatcher rd = req.getRequestDispatcher("/ms");
			rd.forward(req, res);
			
		}
		else
		{
			RequestDispatcher rd = req.getRequestDispatcher("/ps");
			rd.forward(req, res);
			
		}
		
	}

}
