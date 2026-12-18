package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class JdbcApp2 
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
			Connection con =DriverManager.getConnection(DBurl , uname , pwd);
			Statement stmt = con.createStatement();
			System.out.println("Connection established");
			 ResultSet rs= stmt.executeQuery("select * from emp"); 
			 System.out.println("All Table Data");
			 while(rs.next())
			 {
				 System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getInt(4));
			 }
			 System.out.println("Database connected");
		
			con.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) 
	{
		JdbcApp2 j2 = new JdbcApp2();
		j2.connect();
		
	}

}
