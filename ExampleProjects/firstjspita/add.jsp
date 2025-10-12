<html>
    <body>
        <%

        String num1Str = request.getParameter("num1");
        String num2Str = request.getParameter("num2");

        out.println("First Number: " + num1Str + "<br/>");
        out.println("Second Number: " + num2Str + "<br/>");
        
        %>
    </body>
</html>