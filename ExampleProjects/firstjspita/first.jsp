<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Hello world</h1>
    <%
    out.println("Hello World");
    System.out.println("Hello");
    %>
    <%= 6+9 %>
    <%! int x= 20; %>
    <%   
     out.println("Value is "+x);
    %>

    <%= 9+11 %>
    <h1> 6 +9</h1>
    <c:set var="name" value="John"/>
         My Name is  
    <c:out value="${name}"/>



</body>
</html>