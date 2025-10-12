<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/xml" prefix="x" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
<html>
    <body>
        <h1>JSTL Database Example</h1>
        <sql:setDataSource var="myDS" driver="oracle.jdbc.OracleDriver"
            url="jdbc:oracle:thin:@//localhost:1521/xe"
            user="system" password="system"/>

<%
       String id = request.getParameter("id");
       String name = request.getParameter("name");
       String phonenumber = request.getParameter("phonenumber");
       pageContext.setAttribute("id", id);
       pageContext.setAttribute("name", name);
       pageContext.setAttribute("phonenumber", phonenumber);
%>
        <c:if test="${id != null}">
        <sql:update dataSource="${myDS}" var="result1">
            INSERT INTO STUDENT (ID,NAME,PHONE) VALUES (?,?,?)
            <sql:param value="${id}" />
            <sql:param value="${name}" />
            <sql:param value="${phonenumber}" />
        </sql:update>
        </c:if>

    <b><c:out value="${result1}"/></b>

    <sql:query var="student" dataSource="${myDS}">
        SELECT * FROM STUDENT
    </sql:query>

        <table border="1">
            <tr>
                <th>ID</th>
                <th> Name</th>
                <th>Phno</th>
            </tr>
            <c:forEach var="row" items="${student.rows}">
                <tr>
                    <td><c:out value="${row.ID}"/></td>
                    <td><c:out value="${row.NAME}"/></td>
                    <td><c:out value="${row.PHONE}"/></td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>