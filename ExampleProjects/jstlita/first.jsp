<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<html>
    <body>
        <h2>Welcome to JSP</h2>
        <h3>JSTL Example</h3>
        <c:set var="name" value="Siva"/>
        <c:out value="${name}"/>

        <c:set var="income" value="${9000}"/>
        <c:if test="${income > 8000}">
            <p>My income is: <c:out value="${income}"/><p>
        </c:if>

    
 <p>Formt number is = <fmt:formatNumber value="1232131231" type="currency"  currencySymbol="$"/></p>
	<c:set var="currentdate" value="<%= new java.util.Date() %>" />
	
	<c:out value="${currentdate }"/>
	<p>Formatted Date <fmt:formatDate value="${currentdate}" pattern="dd-MM-YYYY"/></p>
	
	
	<c:set var="namestr" value="SRKR Engineering College"/>
	<c:out value="${fn:toUpperCase(namestr)}"/>
	
	<c:set var="numlist" value="${fn:split('1,2,3,4',',')}"/>
	<c:out value="${numlist[0]}"/>
	
	
	<c:set var="numberlist" value="${fn:split('1,2,3,4',',')}" />
	<c:forEach var="num" items="${numberlist}" >
	<p> ${num} </p>
	</c:forEach>


    </body>
</html>