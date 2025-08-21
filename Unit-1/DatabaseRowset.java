// Java Program to Illustrate RowSet in JDBC

// Importing database
import java.sql.*;
import javax.sql.*;
// Main class
class DatabaseRowset {

    // Main driver method
    public static void main(String args[])
    {

        // Try block to check for exceptions
        try {

            // Loading and registering drivers
            Class.forName(
                "oracle.jdbc.driver.OracleDriver");

            // Creating a RowSet
            JdbcRowSetrowSet = RowSetProvider.newFactory().createJdbcRowSet();

            // Setting URL, username, password
            rowSet.setUrl("jdbc:oracle:thin:@localhost:1521:xe");
            rowSet.setUsername("system");
            rowSet.setPassword("system");

            // Creating a query
            rowSet.setCommand("select * from Student");

            // Executing the query
            rowSet.execute();

            // Processing the results
            while (rowSet.next()) {

                // Print and display commands
                System.out.println("RollNo: "+ rowSet.getInt(1));
                System.out.println("Name: "+ rowSet.getString(2));
                System.out.println("Marks: "+ rowSet.getString(3));
            }
        }

        // Catch block to handle the exceptions
        catch (Exception e) {

            // Print and display the exception along with
            // line number using printStackTrace() method
            e.printStackTrace();
        }
    }
}