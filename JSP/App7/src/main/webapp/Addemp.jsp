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
	String data=(String)request.getAttribute("msg");
	out.println(data+"<br><br>");
%>
<a href="emp.html">Add Employee Data</a><br><br>
<a>view Employee Data</a>
</body>
</html>