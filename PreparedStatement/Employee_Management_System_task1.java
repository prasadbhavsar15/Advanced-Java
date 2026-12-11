package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class Employee_Management_System_task1 
{
	String driver = "oracle.jdbc.OracleDriver";
	String url ="jdbc:oracle:thin:@localhost:1521:FREE";
	String uname ="prasad";
	String upwd = "prasad";
	String add ="insert into employee_db values (?,?,?,?,?,?)";
	Scanner sc = new Scanner(System.in);
	Connection getCon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(url,uname,upwd);
			System.out.println("\nConnection Sucessfully Created :)");	
			System.out.println("----------------------------------------------------");
			Thread.sleep(1000);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	public void addEmployee()
	{
		int rowcount=0;
		try
		{
			Connection con = getCon();
			PreparedStatement stmt = con.prepareStatement(add);
			
			try {
				System.out.print("Enter Employee ID :");int emp_id=Integer.parseInt(sc.nextLine());
				System.out.print("Enter Emmplyee Name :");String emp_name = sc.nextLine();
				System.out.print("Enter Employee Age :"); int emp_age = Integer.parseInt(sc.nextLine());
				System.out.print("Enter Employee Department :"); String emp_dept = sc.nextLine();
				System.out.print("Enter Employee Salary :"); Double emp_sal = Double.parseDouble(sc.nextLine());
				System.out.print("Enter Employee Email :"); String emp_email = sc.nextLine();
				stmt.setInt(1, emp_id);
				stmt.setString(2, emp_name);
				stmt.setInt(3, emp_age);
				stmt.setString(4, emp_dept);
				stmt.setDouble(5, emp_sal);
				stmt.setString(6, emp_email);
				rowcount =stmt.executeUpdate();
				}
			
				catch(NumberFormatException e)
				{
					System.out.println("please enter valid ammount");
					return;
				}			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}	
	
		if(rowcount ==1)
		{
			System.out.println("Data Inserted Sucessfully!!");
		}
		else
			System.out.println("Data Not Inserted");
}
	
	public void viewAllEmployee()

	{
		try
		{
			Connection con = getCon();
			PreparedStatement stmt =con.prepareStatement("Select * from employee_db");
			ResultSet rs = stmt.executeQuery();
			System.out.println("----------------------------------------------------\n");
			while(rs.next())
			{
				System.out.println("Id :"+rs.getInt(1)+" Name :"+rs.getString(2)+" Age :"+rs.getInt(3)+" Department :"+rs.getString(4)+" Salary :"+rs.getInt(5)+" Email :"+rs.getString(6));
			}
			System.out.println("\n----------------------------------------------------\n");
			
		}
		catch(Exception e )
		{
			e.printStackTrace();
		}
	}
	
	public void searchEmployee()
	{
		try
		{
			Connection con = getCon();
			PreparedStatement stmt = con.prepareStatement("select * from employee_db where emp_id = ?");
			System.out.print("Enter Employee ID :"); int id = Integer.parseInt(sc.nextLine());
			stmt.setInt(1, id);
			ResultSet rs= stmt.executeQuery();
			System.out.println("----------------------------------------------------\n");
			while(rs.next())
			{
				System.out.println("Id :"+rs.getInt(1)+" Name :"+rs.getString(2)+" Age :"+rs.getInt(3)+" Department :"+rs.getString(4)+" Salary :"+rs.getInt(5)+" Email :"+rs.getString(6));
			}
			System.out.println("\n----------------------------------------------------\n");
									
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void updateEmployee()
	{
		try
		{
			Connection con = getCon();
			PreparedStatement stmt = con.prepareStatement("update employee_db set name =? , age=? , department =?, salary =? , email=? where emp_id = ?");
			System.out.println("Enter Employee ID :");int id = Integer.parseInt(sc.nextLine());
			stmt.setInt(6, id);
			
			System.out.print("Enter Eomplyee Name :");String emp_name = sc.nextLine();
			System.out.print("Enter EMployee Age :"); int emp_age = Integer.parseInt(sc.nextLine());
			System.out.print("Enter EMployee Department :"); String emp_dept = sc.nextLine();
			System.out.print("Enter EMployee Salary :"); Double emp_sal = Double.parseDouble(sc.nextLine());
			System.out.print("Enter EMployee Email :"); String emp_email = sc.nextLine();
			stmt.setString(1, emp_name);
			stmt.setInt(2, emp_age);
			stmt.setString(3, emp_dept);
			stmt.setDouble(4, emp_sal);
			stmt.setString(5, emp_email);
			stmt.executeUpdate();
			int rowcount = stmt.executeUpdate();
			
			if(rowcount==1)
			{
				System.out.println("Updated!!!");
			}
			else
				System.out.println("Not Updated!!!");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void deleteEmp()
	{
		try
		{
			Connection con = getCon();
			PreparedStatement stmt = con.prepareStatement("delete employee_db where emp_id =?");
			System.out.println("Enter Employee ID :"); int id = Integer.parseInt(sc.nextLine());
			stmt.setInt(1, id);
			stmt.execute();
			System.out.println("Deleted..!!");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void deptemp()
	{
		try
		{
			Connection con = getCon();
			PreparedStatement stmt = con.prepareStatement("select * from employee_db where department = ?");
			System.out.print("Enter Employee ID :"); String dept = sc.nextLine();
			stmt.setString(1, dept);
			ResultSet rs= stmt.executeQuery();
			System.out.println("----------------------------------------------------\n");
			while(rs.next())
			{
				System.out.println("Id :"+rs.getInt(1)+" Name :"+rs.getString(2)+" Age :"+rs.getInt(3)+" Department :"+rs.getString(4)+" Salary :"+rs.getInt(5)+" Email :"+rs.getString(6));
			}
			System.out.println("\n----------------------------------------------------\n");
									
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void maxSal()
	{
		try
		{
			Connection con = getCon();
			PreparedStatement stmt = con.prepareStatement("select * from employee_db where salary=(SELECT MAX(salary) FROM employee_db) ");
			ResultSet rs = stmt.executeQuery();
			System.out.println("----------------------------------------------------\n");
			while(rs.next())
			{
				System.out.println("Id :"+rs.getInt(1)+" Name :"+rs.getString(2)+" Age :"+rs.getInt(3)+" Department :"+rs.getString(4)+" Salary :"+rs.getInt(5)+" Email :"+rs.getString(6));
			}
			System.out.println("\n----------------------------------------------------\n");
					
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void employeeOperation()
	{
		System.out.println("Welcome to Employee Management System task1 ..\n");
		System.out.println("----------------------------------------------------");
		while (true)
		{
			System.out.println("1. Add Employee\n2. View All Employees\n3. Search Employee\n4. Update Employee\n5. Delete Employee\n6. Find Highest Salary\n7. Find Employees by Department\n8. Exit\n");
			System.out.println("----------------------------------------------------\n");
			System.out.print("Enter choice :");
			int optno = Integer.parseInt(sc.nextLine());
			switch(optno)
			{
				case 1 :
				{
					addEmployee();
					break;
				}
				case 2 :
				{
					viewAllEmployee();
					break;
				}
				case 3 :
				{
					searchEmployee();
					break;
				}
				case 4 :
				{
					updateEmployee();
					break;
				}
				case 5 :
				{
					deleteEmp();
					break;
				}
				case 6 :
				{
					maxSal();
					break;
				}
				case 7 :
				{
					deptemp();
					break;
				}
				case 8 :
				{
					System.out.println("Thank you for Using this Application!!");
					System.exit(0);
					break;
				}
			}
		}
		
		
	}
	
	public static void main(String[] args) 
	{
		Employee_Management_System_task1 emp1=new Employee_Management_System_task1();
		emp1.getCon();
		emp1.employeeOperation();
		
	}

}
