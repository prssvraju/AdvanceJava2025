import java.sql.*;
class TrxaExample 
{
    public static void main(String[] args)throws Exception 
    {
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con =DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","system","system");
        System.out.println("driver is loaded");
        Statement stmt=con.createStatement();
        con.setAutoCommit(false);
        try
        {
            int i1=stmt.executeUpdate("insert into student values(1207,'rahul','9951268888')");
            int i3=stmt.executeUpdate("delet from student where id=1204");
            con.commit();
            System.out.println("Transaction is success");
        }//end of try
        catch (SQLException e)
        {
            try
            {
                con.rollback();
                System.out.println("Trasaction is failed");
            }
            catch (SQLException ex)
            {
                System.out.println(ex);
            }
            e.printStackTrace();
        }//end of catch
        stmt.close();
        con.close();
        System.out.println("connection is closed");
    } //end of main
} //