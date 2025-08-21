import java.sql.*;
class DatabaseConnection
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
           while (resultSet.next()) {
               // Assuming your table has a column named "name"
               String name = resultSet.getString("name");
               System.out.println("Name: " + name);
           }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}