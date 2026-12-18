package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ps")
public class Product extends GenericServlet 
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String pname = req.getParameter("pname");
		String pid = req.getParameter("pid");
		int qty = Integer.parseInt(req.getParameter("qty"));
		double price = Double.parseDouble(req.getParameter("qty"));
		
		pw.println("Product name :"+pname+"<br><br>");
		pw.println("Product ID :"+pid+"<br><br>");
		pw.println("Product Qty :"+qty+"<br><br>");
		if(qty >= 5)
		{
			pw.println("Price :"+price+"<br><br>");
		}
		else
		{			
			pw.println("Price"+(price+(price*0.10))+"<br><br>");
		}
	}
	

}
