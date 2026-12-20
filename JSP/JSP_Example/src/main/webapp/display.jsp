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
		String name = request.getParameter("name");
		String id = request.getParameter("pid");
		String price = request.getParameter("amt");
		String qty = request.getParameter("qty");
		
		
		out.println("Product Details");
		out.println("Product Name :"+ name+"<br><br>");
		out.println("Product ID :"+ id+"<br><br>");
		out.println("Product Price :"+ price+"<br><br>");
		out.println("Product Quantity :"+ qty+"<br><br>");

		
%>

</body>
</html>