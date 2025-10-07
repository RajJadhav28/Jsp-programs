<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%@page import="bean.LoginDao"%>
<jsp:useBean id="obj" class="bean.User"/>
<jsp:setProperty property="*" name="obj"/>
<%
boolean status=LoginDao.validate(obj);
if(status){
	out.println("You are successfully logged In");
	session.setAttribute("session","TRUE");
	%>
	<jsp:include page="Welcome.jsp"></jsp:include>
	<%
}else{
	out.print("<font color='red'>Sorry email id or password mismatch</font>");
	%>
	<jsp:include page="login.jsp"></jsp:include>
	<% 
}
%>
</body>
</html>