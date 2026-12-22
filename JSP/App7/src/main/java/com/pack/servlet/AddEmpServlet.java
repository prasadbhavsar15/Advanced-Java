package com.pack.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.bin.EmpBin;
import com.emp.dao.AddEmpDao;

@WebServlet("/aes")
public class AddEmpServlet extends HttpServlet
{
	@Override
	protected  void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException , IOException
	{
		 EmpBin bin=new EmpBin();
		 bin.setEmpID(req.getParameter("id"));
		 bin.setEmpFname(req.getParameter("fname"));
		 bin.setEmpLname(req.getParameter("lname"));
		 bin.setEmpSal(Integer.parseInt(req.getParameter("sal")));
		 bin.setEmpAdd(req.getParameter("add"));
		 
		 int rowcount = new AddEmpDao().insertData(bin);
		 
		 if(rowcount==1)
		 {
			 req.setAttribute("msg", "Sucessfully Added in Database");
			 req.getRequestDispatcher("Addemp.jsp").forward(req, res);
		 }
		 else
		 {
		 }
		
	}
}
