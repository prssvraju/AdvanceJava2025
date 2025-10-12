<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/xml" prefix="x" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
<html>
    <body>
        <h1>JSTL Database Example</h1>
        <sql:setDataSource var="myDS" driver="oracle.jdbc.OracleDriver"
            url="jdbc:oracle:thin:@//localhost:1521/xe"
            user="system" password="system"/>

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