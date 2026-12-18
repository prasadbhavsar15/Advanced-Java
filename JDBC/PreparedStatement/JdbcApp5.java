package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class JdbcApp5 
{
	public static String driver = "oracle.jdbc.OracleDriver";
	public static String url ="jdbc:oracle:thin:@localhost:1521:Free";
	public static String uname = "prasad";
	public static String pwd = "prasad";
	
	public static Scanner sc = new Scanner(System.in);	
	public static Connection getcon()
	{
		Connection con = null;
		try
		{
			con = DriverManager.getConnection(url,uname, pwd);
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	public static void addBook()
	{
		Connection con = getcon();
		PreparedStatement psmt1;
		try 
		{
			psmt1 = con.prepareStatement("insert into library2 values(?,?,?,?,?)");
		
			System.out.println("---------------------------------\nAdding Book Details");
			System.out.println("Enter Book ID :");
			String bID1 = sc.nextLine();
			System.out.println("Enter Book Name :");
			String bName1 = sc.nextLine();
			System.out.println("Enter Book Author :");
			String bAuthor1 = sc.nextLine();
			System.out.println("Enter Book Genere :");
			String bGenere1 = sc.nextLine();
			System.out.println("Enter Book Book-Cost :");
			int bCost1 = Integer.parseInt(sc.nextLine());
			
			psmt1.setString(1, bID1);
			psmt1.setString(2, bName1);
			psmt1.setString(3, bAuthor1);
			psmt1.setString(4, bGenere1);
			psmt1.setInt(5, bCost1);
			
			int count = psmt1.executeUpdate();
			System.out.println("---------------------------------");
			if(count == 1)
			{
				System.out.println("Insertion Sucesfull..");
			}
			else
			{
				System.out.println("Insertion Failed");
			}
			System.out.println("---------------------------------");
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	public static void searching()
	{
		try
		{
			Connection con = getcon();
			PreparedStatement psmt2 = con.prepareStatement("select * from library2 where BOOKID  =?");
			System.out.println("Searching Book Details");
			System.out.println("Enter Book ID :");
			String bID2 = sc.nextLine();
			psmt2.setString(1, bID2);
			ResultSet rs = psmt2.executeQuery();
			System.out.println("---------------------------------");
			while(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2) +" "+rs.getString(3)+" "+rs.getString(4) +" "+rs.getInt(5));
			}		
			System.out.println("---------------------------------");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public static void delete()
	{
		try
		{
			Connection con = getcon();			
			PreparedStatement psmt3 = con.prepareStatement("delete from library2 where BOOKID =?");
			System.out.println("Deleting Book Details");
			System.out.println("Enter Book ID :");
			String bID3 = sc.nextLine();
			psmt3.setString(1,bID3);
			int rowcount= psmt3.executeUpdate();
			System.out.println("---------------------------------");
			if(rowcount==1)
			{
				System.out.println("Delete sucessfully");
			}
			else
			{
				System.out.println("Delete Failed");
			}
			System.out.println("---------------------------------");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void display()
	{
		try
		{
			Connection con = getcon();			
			PreparedStatement psmt4 = con.prepareStatement("Select * from library2");
			System.out.println("Displaying Book Details");
			ResultSet rs1 = psmt4.executeQuery();
			System.out.println("---------------------------------");
			while(rs1.next())
			{
				System.out.println(rs1.getString(1)+" "+rs1.getString(2) +" "+rs1.getString(3)+" "+rs1.getString(4) +" "+rs1.getInt(5));
			}
			System.out.println("---------------------------------");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void managedata()
	{			
			while(true)
			{
				System.out.println("---------------------------------\nWelcome to Library management system");
				System.out.println("1. Add Book \n2. Retrive Book \n3. Delete Book \n4. Display Books \n---------------------------------");
				int choice = Integer.parseInt(sc.nextLine());
				
				switch(choice)
				{
				case 1:
					addBook();
					break;
					
				case 2:
					searching();
					break;
				case 3:
					delete();
					break;
				case 4:
					display();
					break;
				case 5:
					System.out.println("Exiting system");
					System.exit(0);
				}
			}
	}
	
	public static void main(String[] args) 
	{
		managedata();
		
	}

}
