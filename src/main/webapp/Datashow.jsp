<%@page import="lax.pari.web.model.Data"%>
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
	 Data d= (Data)request.getAttribute("data");
	out.println(d);
	%>
</body>
</html>