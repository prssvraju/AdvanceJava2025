import java.io.IOException;
 import java.io.PrintWriter;
 import java.sql.Connection;
 import java.sql.DriverManager;
 import java.sql.PreparedStatement;
 import javax.servlet.ServletException;
 import javax.servlet.annotation.WebServlet;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 @WebServlet("/insert")
 public
class InsertServlet extends HttpServlet {
     protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
         String id = request.getParameter("id");
         String username = request.getParameter("username");
         String phno = request.getParameter("phno");
         PrintWriter out = response.getWriter();
         try {
             Class.forName("oracle.jdbc.OracleDriver");
             Connection con = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe", "system", "system");
             PreparedStatement ps = con.prepareStatement("insert into student(id, name,phone) values(?, ?,?)");
             ps.setString(1, id);
             ps.setString(2, username);
             ps.setString(3, phno);

             int result = ps.executeUpdate();

             response.setContentType("text/html");
             if (result > 0) {
                 out.println("<h1>Registration Successful</h1>");
             } else {
                 out.println("<h1>Registration Failed</h1>");
             }
         } catch (Exception e) {
            out.println("<h1>Error: " + e.getMessage() + "</h1>");
            e.printStackTrace();
         }
     }
 }