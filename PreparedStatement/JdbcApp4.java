package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcApp4 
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
	
	public void patientOperation()
	{
		try
		{
			Connection con = getcon();
			PreparedStatement psmt1 = con.prepareStatement("insert into patient values(?,?,?,?)");
			PreparedStatement psmt2 = con.prepareStatement("select * from patient");
			PreparedStatement psmt3 = con.prepareStatement("select * from patient where pid=?");
			PreparedStatement psmt4 = con.prepareStatement("update patient set pcontact =? where pid =?");
			PreparedStatement psmt5 = con.prepareStatement("delete from patient where pid=?");
			
			while(true)
			{
				System.out.println("\nWelcome to patient block\n");
				System.out.println("1)Add Patient Details\n2)View Patient Details \n3)Search Patient Details \n4)Update Patient Details \n5)Delete Patient Details \n6)Exit \n--------------------------------");
				int choice = Integer.parseInt(sc.nextLine());
				
				switch(choice)
				{
				case 1:
					System.out.println("--------------------------------\nAdding Patient Details :");
					System.out.print("Enter Patient ID :"); String pid1 = sc.nextLine();
					System.out.print("Enter Patient name :"); String pname1 = sc.nextLine();
					System.out.print("Enter Patient Age :"); int page1 = Integer.parseInt(sc.nextLine());
					System.out.print("Enter Patient PH-NO :"); long pconatct1 = Long.parseLong(sc.nextLine());
					
					if(Integer.parseInt(pid1) <= 0)
					{
						 System.err.println(pid1 + " could not be negative or zero");
					}
					else
					{
						psmt1.setString(1, pid1);
						psmt1.setString(2, pname1);
						psmt1.setInt(3, page1);
						psmt1.setLong(4, pconatct1);
						
						 int rowcount1=psmt1.executeUpdate();
						 if(rowcount1 ==1)
						 {
							 System.out.println(pid1+" Record inserted !!");
						 }
						 else
						 {
							 System.out.println("Record Insertion failed !!");
						 }
					}
					 System.out.println("--------------------------------");
					 break;
				case 2:
					System.out.println("--------------------------------\nDisplay Patient Details :");
					
					ResultSet rs1=psmt2.executeQuery();
					while(rs1.next())
					{
						System.out.println(rs1.getString(1)+" "+rs1.getString(2) +" "+rs1.getInt(3)+" "+rs1.getLong(4));
					}
					System.out.println("--------------------------------");
					break;
				case 3:
					System.out.println("--------------------------------\nSearching Patient Details");
					System.out.println("Enter Patient ID :");
					String pid2 = sc.nextLine();
					psmt3.setString(1, pid2);
					ResultSet rs2 = psmt3.executeQuery();
				
						if (rs2.next())
						{
							System.out.println(rs2.getString(1)+" "+rs2.getString(2) +" "+rs2.getInt(3)+" "+rs2.getLong(4));
						}
						else
						{
							System.out.println("Patient Details Not Found");
						}
						System.out.println("--------------------------------");
					
					break;
				case 4:
					System.out.println("--------------------------------\nUpdate Patient Details");
					System.out.print("Enter Patient ID :"); String pid3=sc.nextLine();
					System.out.print("Enter Updated PH-NO :"); long pcontact3 = Long.parseLong(sc.nextLine());
					psmt4.setString(2, pid3);
					psmt4.setLong(1, pcontact3);
					int rowcount =psmt4.executeUpdate();
					if(rowcount==1)
					{
						System.out.println("Update sucessfully");
					}
					else
					{
						System.out.println("Update Failed");
					}
					System.out.println("--------------------------------");
					break;
				case 5 :
					System.out.println("--------------------------------\nDeleting Patient Details");
					System.out.print("Enter Patient ID :"); String pid5 = sc.nextLine();
					psmt5.setString(1, pid5);
					int rowcount5= psmt5.executeUpdate();
					if(rowcount5==1)
					{
						System.out.println("Delete sucessfully");
					}
					else
					{
						System.out.println("Delete Failed");
					}
					System.out.println("--------------------------------");
					break ;
				case 6 :
					System.out.println("Exiting system");
					System.out.println("Thank you ");
					System.out.println("--------------------------------");
					System.exit(0);
					break;
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		JdbcApp4 j4 = new JdbcApp4();
		j4.patientOperation();	
	}
}