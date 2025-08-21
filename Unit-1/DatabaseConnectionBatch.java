import java.sql.*;
class DatabaseConnectionBatch
{
    public static void main(String args[])
    {
        String jdbcUrl = "jdbc:oracle:thin:@//localhost:1521/xe"; // Replace with your database details
        String username = "system"; // Replace with your username
        String password = "system"; // Replace with your password
        Connection connection = null;

        try {

            connection = DriverManager.getConnection(jdbcUrl, username, password);
            Statement statement = connection.createStatement();

            connection.setAutoCommit(false);

            String sql1="insert into student values(1206,'sanjaya','9951268888')";
            String sql2="insert into student values(1207,'ravi','9951268885')";
            String sql3="insert into studen values(1208,'rahul','9951268884')";

            statement.addBatch(sql1);
            statement.addBatch(sql2);
            statement.addBatch(sql3);

            int result[] = statement.executeBatch();
            connection.commit();

            for(int i=0;i<result.length;i++)
            {
                System.out.println("Status of "+i+"is"+result[i]);
            }
        } 
        catch (SQLException e) {
            try
            {
                connection.rollback();
            }
            catch(SQLException re)
            {
                re.printStackTrace();
            }
            e.printStackTrace();
        }
    }

}