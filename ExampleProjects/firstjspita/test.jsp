<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.oracle.com/technetwork/java/index.html" prefix="c" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
   <head>
      <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
      <title>Set Tag</title>
   </head>
   <body>
      <h1>
         <c:set var="name" value="John"/>
         My Name is  
         <c:out value="${name}"/>
      </h1>
   </body>
</html>