import java.sql.*;
class DatabaseConnectionRSMD
{
    public static void main(String args[])
    {
        String jdbcUrl = "jdbc:oracle:thin:@//localhost:1521/xe"; // Replace with your database details
        String username = "system"; // Replace with your username
        String password = "system"; // Replace with your password

        try {

            Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from student") ;
            ResultSetMetaData rstmd = resultSet.getMetaData(); 
           
            int count = rstmd.getColumnCount();
            System.out.println("Count"+count);
            System.out.println("2nd Column name :"+rstmd.getColumnName(2)); 

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}