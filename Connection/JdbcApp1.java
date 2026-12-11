package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

public class JdbcApp1 
{
	void connect()
	{
		String driver = "oracle.jdbc.OracleDriver";
		String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
		String uname = "prasad";
		String pwd = "prasad";
		System.out.println("Connecting to the database");
		try
		{
			Class.forName(driver);
			Connection con =DriverManager.getConnection(DBurl,uname,pwd);
			System.out.println("Connection Created");
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		JdbcApp1 obj = new JdbcApp1();
		obj.connect();
		
	}
}
