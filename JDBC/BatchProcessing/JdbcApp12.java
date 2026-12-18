package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp12
{
	static String driver ="oracle.jdbc.OracleDriver";
	static String dbUrl ="jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "prasad";
	static String upwd ="prasad";
	public Scanner sc = new Scanner (System.in);
	
	public Connection getcon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(dbUrl , uname , upwd); 
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;	
	}
	
	void meth1()
	{
		System.out.println("Implimenting Batch Processing Statement Interface");
		try 
		{
			Connection con = getcon();
			Statement stmt = con.createStatement();
			
			System.out.println("Enter How many query wants to perform :");
			int number = Integer.parseInt(sc.nextLine());
			
			for ( int i =0; i<number ;i++)
			{
				System.out.println("Enter "+i+" Query");
				stmt.addBatch(sc.nextLine());
			}
			System.out.println("All "+number+"Queries Added to the batch");
			int[] arr = stmt.executeBatch();
			for (int data:arr)
			{
				System.out.println("************"+data+"************");
			}
			stmt.clearBatch();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	
	void meth2()
	{
		System.out.println("Implimenting Batch Processing Preoared Statement Interface");
		try 
		{
			Connection con = getcon();
			PreparedStatement pstmt = con.prepareStatement("insert into batchquery values(?,?) ");
			
			System.out.println("Enter How many data want to inset :");
			int number = Integer.parseInt(sc.nextLine());
			
			for ( int i =0; i<number ;i++)
			{
				System.out.println("Enter "+i+" Query");
				
				System.out.println("Enter Id :");
				String id = sc.nextLine();
				System.out.println("Enter name :");
				String name = sc.nextLine();
				
				pstmt.setString(1, id);
				pstmt.setString(2, name);
				pstmt.addBatch();
			}
			System.out.println("All "+number+"data Added to the batch");
			int[] arr = pstmt.executeBatch();
			for (int data:arr)
			{
				System.out.println("************"+data+"************");
			}
			pstmt.clearBatch();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		JdbcApp12 j = new JdbcApp12();
//		j.meth1();
		j.meth2();
		
	}

}
