<%@page import="java.util.Iterator"%>
<%@page import="com.emp.bin.EmpBin"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		ArrayList<EmpBin> al = (ArrayList<EmpBin>)request.getAttribute("list");
	
		if(al.size()==0)
		{
			out.println("Employee Data not found");
		}
		else
		{
			Iterator<EmpBin> i=al.iterator();
			
			while(i.hasNext())
			{
				EmpBin eb = i.next();
				out.println(eb.getEmpID()+" "+eb.getEmpFname()+" "+eb.getEmpLname()+" "+eb.getEmpSal()+" "+eb.getEmpAdd()+"<br><br>");
			}
		}
	%>
	
	<%@ include file="index.html" %>
</body>
</html>