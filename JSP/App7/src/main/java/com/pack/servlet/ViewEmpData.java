package com.pack.servlet;

import java.io.IOException;
import java.rmi.ServerException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.bin.EmpBin;
import com.emp.dao.ViewEmpDAO;

@WebServlet("/view")
public class ViewEmpData  extends HttpServlet
{
	
	@Override
	protected  void doGet(HttpServletRequest req , HttpServletResponse res) throws  IOException, ServletException
	{
		ArrayList<EmpBin> al = new ViewEmpDAO().retriveData();
		
		req.setAttribute("list", al);
		req.getRequestDispatcher("viewEmp.jsp").forward(req, res);
		
	
	}
}
