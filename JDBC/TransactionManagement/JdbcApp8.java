package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

import javax.management.RuntimeErrorException;

public class JdbcApp8 
{
	String driver ="oracle.jdbc.OracleDriver";
	String url ="jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "prasad";
	String pwd = "prasad";
	Scanner sc = new Scanner(System.in);
	
	Connection getcon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(url,uname,pwd);
			System.out.println("Connection Created!!!");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();		}
		return con;
	}
	void bookTicket()
	{
		System.out.println("Implimenting Transaction management system\n");
		try
		{
			Connection con = getcon();
			System.out.println("autoCommit :"+con.getAutoCommit());
			con.setAutoCommit(false); // Disable Auto-Commit 
			System.out.println("autoCommit :"+con.getAutoCommit());
			PreparedStatement psmt1 = con.prepareStatement("update trainseatavailability set AVAILABLE_SEATS = AVAILABLE_SEATS-1 where TRAIN_ID =? and JOURNEY_DATE=? and CLASS =? and AVAILABLE_SEATS>0");
			psmt1.setString(1, "12345");
			psmt1.setString(2, "2024-10-10");
			psmt1.setString(3, "sleeper");
			int rowcount = psmt1.executeUpdate();
			if(rowcount==0)
			{				
				throw new RuntimeException("Seat are not Locked!!!!!");
			}
			System.out.println("Seat Locked Waiting for Payment...");
			Savepoint sp = con.setSavepoint();
			
			
			PreparedStatement psmt2 = con.prepareStatement("insert into bookingdetails values(?,?,?,?,?)");
			psmt2.setString(1, "B101");
			psmt2.setString(2, "12345");
			psmt2.setString(3, "C123");
			psmt2.setInt(4, 15);
			psmt2.setString(5, "Payment Pending");
			int rowcount2= psmt2.executeUpdate();
			if(rowcount2==2)
			{
				throw new RuntimeException("Booking failed.....");
			}
			System.out.println("Waitng for payment status..");
			
			Savepoint sp1 = con.setSavepoint();
			
			PreparedStatement psmt3 = con.prepareStatement("select PAYMENT_STATUS from customerpayment where CUSTOMER_ID =?");
			psmt3.setString(1, "c123");
			ResultSet rs1 = psmt3.executeQuery();
			String status ="Failed";
			if(rs1.next())
				 status=rs1.getString(1);
			if(status.equals("pending"))
			{
				PreparedStatement psmt4 = con.prepareStatement("update bookingdetails set STATUS ='Confrimed' where BOOKING_ID=?");
				psmt4.setString(1, "B101");
				int rowcount3=psmt4.executeUpdate();
				if(rowcount3==0)
				{
					throw new RuntimeException("Criticle error");
				}
				System.out.println("Seat Confrim!!!!!");
				System.out.println("Booking Done");
				con.commit();
			}
			else
			{
				System.out.println("Transaction failed...");
				System.out.println("Rollback to the last savepoint");
				con.rollback();
				
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		JdbcApp8 j8 = new JdbcApp8();
		j8.bookTicket();
		
	}
	

}
