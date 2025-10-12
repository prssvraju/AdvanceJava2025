<sql:setDataSource var="myDataSource"
                       driver="com.mysql.cj.jdbc.Driver"
                       url="jdbc:mysql://localhost:3306/mydatabase"
                       user="root" password="password"/>



<sql:update var="rowsAffected" dataSource="${myDataSource}">
    UPDATE users SET email = 'new@example.com' WHERE id = 1
</sql:update>


<sql:query var="user" dataSource="${myDataSource}">
    SELECT id, name FROM users WHERE id = ?
    <sql:param value="${param.userId}"/>
</sql:query>