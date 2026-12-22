package com.emp.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect 
{
	private static Connection con = null;
	
	private DBConnect() {}
	
	static
	{
		try 
		{
			Class.forName(DBInfo.driver);
			 con = DriverManager.getConnection(DBInfo.url, DBInfo.user, DBInfo.password);
//			 con= DriverManager.getConnection(url, user,password);
//			 System.out.println("Database Connected");			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
	
	public static Connection getcon()
	{
		return con;
	}

	
	
}
