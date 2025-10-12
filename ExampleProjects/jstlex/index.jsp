<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<!--  
		String st= request.getAttribute("name").toString();
		out.println(st);
	
	%>
	<br>
	<p> ${name}</p> -->
	

	<form action=index.jsp metho=get>
		<input type="text" name=number>
		<input type="submit">
	</form>
	
	<c:set var="name" value="Raghu"/>
	<c:out value="${name}"/>
	
	<p> Enter value is <c:out value="${param.number}"/></p>
	
	
	<p>Formt number is = <fmt:formatNumber value="1232131231" type="currency"  currencySymbol="$"/></p>
	
	<c:set var="currentdate" value="<%= new java.util.Date() %>" />
	
	<c:out value="${currentdate }"/>
	<p>Formatted Date <fmt:formatDate value="${currentdate}" pattern="dd-MM-YYYY"/></p>
	
	
	<c:set var="namestr" value="SRKR Engineering College"/>
	<c:out value="${fn:toUpperCase(namestr)}"/>
	
<%-- 	<c:set var="numlist" value="${fn:split(param.name,',')}"/>
	<c:out value="${numlist}"/> --%>
	
	
	<c:set var="numberlist" value="${fn:split(param.number,',')}" />
	<c:forEach var="num" items="${numberlist}" >
	<p> ${num} </p>
	</c:forEach>

	
	
	
</body>
</html>