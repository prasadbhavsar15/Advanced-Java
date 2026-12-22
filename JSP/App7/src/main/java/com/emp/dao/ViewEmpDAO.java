package com.emp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.emp.bin.EmpBin;

public class ViewEmpDAO 
{
	public ArrayList<EmpBin> al = new ArrayList<EmpBin>();	
	
	public ArrayList<EmpBin> retriveData()
	{
		try 
		{
			Connection con = DBConnect.getcon();
			
			PreparedStatement pstmt = con.prepareStatement("select * from emp");
			
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next())
			{
				EmpBin eb = new EmpBin();
				eb.setEmpID(rs.getString(1));
				eb.setEmpFname(rs.getString(2));
				eb.setEmpLname(rs.getString(3));
				eb.setEmpSal(rs.getInt(4));
				eb.setEmpAdd(rs.getString(5));
				al.add(eb);
				
			}
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return al;
	}
}
