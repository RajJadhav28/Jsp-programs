<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%@page import="bean.RegistrationDao"%>
<jsp:useBean id="obj" class="bean.User"/>
<jsp:setProperty property="*" name="obj"/>
<%
int status=RegistrationDao.register(obj);
if(status>0)
	out.print("You are successfully registered.");
%>
	<jsp:include page="login.jsp"></jsp:include>
</body>
</html>