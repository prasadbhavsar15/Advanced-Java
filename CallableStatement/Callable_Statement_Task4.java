package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.Scanner;

public class Callable_Statement_Task4 
{
	String driver ="oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String unmae ="prasad";
	String pwd ="prasad";
	Scanner sc = new Scanner(System.in);

	public Connection getCon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(url, unmae, pwd);
			CallableStatement stmt = con.prepareCall("call insertdetails(?,?,?,?,?,?)");
			System.out.println("Enter Student ID :"); int id = Integer.parseInt(sc.nextLine());
			System.out.println("Enter Student Name :"); String sname = sc.nextLine();
			System.out.println("Enter Student Email :"); String email =sc.nextLine();
			System.out.println("Enter Student Course ID :"); int cid = Integer.parseInt(sc.nextLine());
			System.out.println("Enter Student Course Name :"); String cname = sc.nextLine();
			System.out.println("Enter Student Course Fees :"); double fee = Double.parseDouble(sc.nextLine());
			
			stmt.setInt(1, id);
			stmt.setString(2, sname);
			stmt.setString(3, email);
			stmt.setInt(4, cid);		
			stmt.setString(5, cname);
			stmt.setDouble(6, fee);
			System.out.println("Data Inserted!!!!");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}

	
	public static void main(String[] args) 
	{
		Callable_Statement_Task4 c4 = new Callable_Statement_Task4();
		c4.getCon();
		
	}

}
