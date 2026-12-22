package com.emp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.emp.bin.EmpBin;

public class AddEmpDao 
{
	public int insertData(EmpBin eb)
	{
		int rowcount=0;
		try 
		{
			Connection con =DBConnect.getcon();
			
			PreparedStatement pstmt = con.prepareStatement("insert into emp values(?,?,?,?,?)");
			pstmt.setString(1, eb.getEmpID());
			pstmt.setString(2, eb.getEmpFname());
			pstmt.setString(3, eb.getEmpLname());
			pstmt.setInt(4, eb.getEmpSal());
			pstmt.setString(5, eb.getEmpAdd());
			
			rowcount= pstmt.executeUpdate();
			
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return rowcount;
	}

}
