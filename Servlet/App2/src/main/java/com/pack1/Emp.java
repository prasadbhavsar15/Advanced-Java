package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class Emp extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String name = req.getParameter("name");
		String id = req.getParameter("id");
		String salary = req.getParameter("salary");
		String exp = req.getParameter("exp");
		
		double sal = Double.parseDouble(salary);
		int ex = Integer.parseInt(exp);
		
		pw.println("Employee Name :"+name+"<br><br>");
		pw.println("Employee ID :"+id+"<br><br>");
		if(ex >= 5)
		{
			pw.println("Employee salary :"+(sal+(sal*0.10))+"<br><br>");			
		}
		else 
		{
			
			pw.println("Employee salary :"+salary+"<br><br>");			
		}
		
		pw.println("Employee Experiance :"+exp+"<br><br>");
		
		
	}

}
