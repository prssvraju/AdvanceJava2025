import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DisplayDataServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<String[]> data = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            // Load the JDBC driver
            Class.forName("oracle.jdbc.OracleDriver"); // Example for MySQL

            // Connect to the database
            connection = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe", "system", "system");

            // Create a statement
            statement = connection.createStatement();

            // Execute a query
            resultSet = statement.executeQuery("SELECT id, name, phone FROM student");

            // Process the result set and store data
            while (resultSet.next()) {
                String[] row = new String[3]; // Adjust size based on number of columns
                row[0] = resultSet.getString("id");
                row[1] = resultSet.getString("name");
                row[2] = resultSet.getString("phone");
                data.add(row);
            }

            // Store the data in the request as an attribute
            request.setAttribute("userData", data);

            // Forward the request to the JSP page
            RequestDispatcher dispatcher = request.getRequestDispatcher("/display-table.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            // Handle exceptions appropriately, e.g., display an error page
        } finally {
            // Close resources in a finally block
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}