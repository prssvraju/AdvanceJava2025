import java.sql.*;
import java.util.*;
class DatabaseStored
{
    public static void main(String args[])
    {
        String jdbcUrl = "jdbc:oracle:thin:@//localhost:1521/xe"; // Replace with your database details
        String username = "system"; // Replace with your username
        String password = "system"; // Replace with your password

        try {

            Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
            
            //String plSql = "{call getEmpSal(?,?)}";
            String plSql = "{call insertemp(?,?,?,?)}";
            CallableStatement callableStatement = connection.prepareCall(plSql);
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the Emp_ID");
            String e_id=sc.next();

            System.out.println("Enter the Emp_Name");
            String e_name=sc.next();

            System.out.println("Enter the Emp_Sal");
            String e_sal=sc.next();

            /*
             * Bind IN parameter first, then bind OUT parameters
             */

            callableStatement.setString(1, e_id);
            callableStatement.setString(2, e_name);
            callableStatement.setString(3, e_sal);
            

            /*
             * Register OUT Parameters
             */

            callableStatement.registerOutParameter(4, java.sql.Types.VARCHAR);

            /*
             * Use execute method to run the stored procedure.
             */

            callableStatement.execute();

            /*
             * Retrieve countryName with getXXX method
             */
            
            String res = callableStatement.getString(4);
            System.out.println("Status : " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}