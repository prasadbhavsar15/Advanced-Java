package com.pack1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JdbcApp11 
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
		Connection con = getcon();
		System.out.println("Enter Picture ID :"); String id = sc.nextLine();
		try 
		{
			System.out.println("Inserting Image into Database...");
			PreparedStatement pstmt = con.prepareStatement("insert into BLOBMYDATA values(?,?)");
			pstmt.setString(1, id);
			FileInputStream fis = new FileInputStream("D:\\Streams\\pic1.jpg");
			pstmt.setBlob(2, fis,fis.available());
			int rowcount = pstmt.executeUpdate();
			if(rowcount ==1)
			{
				System.out.println("picture inserted");
				
			}
			else
			{
				System.out.println("Picture not inserted!!");
			}
		} 
		
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		meth2(id,con);
		
	}
	void meth2(String id , Connection con)
	{
		
		System.out.println("Retriving image into database...");
		try 
		{
			PreparedStatement pstmt2 = con.prepareStatement("select PIC from BLOBMYDATA where PIC_ID =?");
			pstmt2.setString(1, id);
			ResultSet rs = pstmt2.executeQuery();
			FileOutputStream fis = new FileOutputStream("D:\\Streams\\pic2.jpg");
			if(rs.next())
			{
				Blob b = rs.getBlob(1);
				byte arr[] = b.getBytes(1, (int)b.length());
				fis.write(arr);
				System.out.println("Image Retrive Completed!!!");
			}
			else
			{
				System.out.println("Image not Retrived!!!1");
			}
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	void meth3()
	{
		Connection con = getcon();
		System.out.println("Inserting Clob File");
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("insert into CLOBMYDATA values(?,?)");
			pstmt.setString(1, "101");
			FileReader fr = new FileReader("D:\\Streams\\file1.txt");
			pstmt.setClob(2, fr);
			int rowcount = pstmt.executeUpdate();
			if (rowcount==1)
			{
				System.out.println("File Inserted");
			}else
			{
				System.out.println("File Not Inserted");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Retriving CLob file");
		
		try {
			PreparedStatement pstmt1 = con.prepareStatement("select FILE_NAME from CLOBMYDATA where FILE_ID=?");
			pstmt1.setString(1, "101");
			ResultSet rs = pstmt1.executeQuery();
			if(rs.next())
			{
				Clob c = rs.getClob(1);
				Reader data = c.getCharacterStream();
				BufferedReader br = new BufferedReader(data);
				FileWriter fw = new FileWriter("D:\\Streams\\file2.txt");
				String line ;
				while((line = br.readLine())!=null)
				{
					fw.write(line);
				}
				System.out.println("Clob Data Retrive");
			}
			else
			{
				System.out.println("Invalid id ");
			}
		}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		JdbcApp11 obj = new JdbcApp11();
		obj.meth3();
		
		
	}
}
