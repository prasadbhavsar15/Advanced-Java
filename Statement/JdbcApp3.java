package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp3 
{
	static String driver = "oracle.jdbc.OracleDriver";
	static String url ="jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "prasad";
	static String pwd = "prasad";
	public static Scanner sc = new Scanner(System.in);
	
	 Connection getcon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			 con = DriverManager.getConnection(url,uname,pwd);
			 System.out.println("Database Connected");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	
	public static void main(String[] args) 
	{
		JdbcApp3 j3 = new JdbcApp3();
		j3.getcon();
		
		
	}
}
