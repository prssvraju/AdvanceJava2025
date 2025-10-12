<%@ page errorPage="mesg.jsp" %>
<html>
    <body>
        <%
            String n1 = request.getParameter("n1");
            String n2 = request.getParameter("n2");
            int a = Integer.parseInt(n1);
            int b = Integer.parseInt(n2);   
            int c=a/b;
            out.println("Result is: "+c);
            %>
    </body>
</html>