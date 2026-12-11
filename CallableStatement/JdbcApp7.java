package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class JdbcApp7 
{
	String driver ="oracle.jdbc.OracleDriver";
	String url ="jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "prasad";
	String pwd = "prasad";
	Scanner sc = new Scanner(System.in);
	
	void meth1()
	{
		try 
		{
			Class.forName(driver);
			Connection con =DriverManager.getConnection(url,uname,pwd);
			CallableStatement cstm = con.prepareCall("call insertEmpData(?,?,?,?,?)");
			System.out.println("Enter user id :"); String id = sc.nextLine();
			System.out.println("Enter name :"); String name = sc.nextLine();
			System.out.println("Enter designation :");String desg = sc.nextLine();
			System.out.println("Enter basic salary :"); int basic = Integer.parseInt(sc.nextLine());
			float tsal =(float) (basic+(basic *0.35)+(basic*0.10));
			
			cstm.setString(1, id);
			cstm.setString(2, name);
			cstm.setString(3, desg);
			cstm.setInt(4, basic);
			cstm.setFloat(5, tsal);
			boolean flag = cstm.execute();
			if(flag)
			{
				System.out.println("Data not inserted!!!");
			}
			else
				System.out.println("Data inserted!!!");
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void meth2()
	{
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url,uname , pwd);
			CallableStatement cstmt = con.prepareCall(" call retrivedetails (?,?,?,?,?)");
			System.out.println("Enter Employee ID :"); String id = sc.nextLine();
			cstmt.setString(1, id);
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, Types.VARCHAR);
			cstmt.registerOutParameter(4, Types.NUMERIC);
			cstmt.registerOutParameter(5, Types.FLOAT);
			cstmt.execute();
			System.out.println("Employee ID :"+id);
			System.out.println("EMployee Name :"+cstmt.getString(2));
			System.out.println("EMployee Designation :"+cstmt.getString(3));
			System.out.println("EMployee BAsic sal :"+cstmt.getInt(4));
			System.out.println("EMployee Total sal :"+cstmt.getFloat(5));
		}
		
		catch(Exception e)
		{
			e.printStackTrace();		}
	}
	
	
	public void meth3()
	{
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url,uname , pwd);
			CallableStatement cstmt = con.prepareCall("{ call ? := retriveTsal(?) }");
			System.out.println("Enter Employee ID :"); String id = sc.nextLine();
			cstmt.setString(2, id);
			cstmt.registerOutParameter(1, Types.FLOAT);
			cstmt.execute();
			System.out.println("Employee id "+id+" is salary having :"+cstmt.getFloat(1));
			
		}
		catch (Exception e)
		{
			e.printStackTrace();
			
		}
	}
	
	
	public static void main(String[] args) 
	{
		JdbcApp7 j7 = new JdbcApp7();
//		j7.meth2();
		j7.meth3();
	}

}
