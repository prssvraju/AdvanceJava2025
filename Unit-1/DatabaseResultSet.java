import java.sql.*;
class DatabaseResultSet
{
    public static void main(String args[])
    {
        String jdbcUrl = "jdbc:oracle:thin:@//localhost:1521/xe"; // Replace with your database details
        String username = "system"; // Replace with your username
        String password = "system"; // Replace with your password
        try {
            //Class.forName("oracle.jdbc.OracleDriver");
            Connection con = DriverManager.getConnection(jdbcUrl, username, password);
            //Statement stmt = con.createStatement();
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            //PreparedStatement pst = con.preparedStatement("select * from student",ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE)
            //Retrieving the data
            ResultSet rs = stmt.executeQuery("select id,name,phone from student");
            if(rs.next()) {
                System.out.println("Obtained Resultset object is not empty its contents are:");
                rs.beforeFirst();
                while(rs.next()) {
                    System.out.print("ID: "+rs.getInt("ID")+", ");
                    System.out.print("Name: "+rs.getString("NAME")+", ");
                    System.out.print("Phno: "+rs.getString("PHONE")+", ");
                    System.out.println();
                }
                System.out.println("In Reverse Order");
                 while(rs.previous()) {
                    System.out.print("ID: "+rs.getInt("ID")+", ");
                    System.out.print("Name: "+rs.getString("NAME")+", ");
                    System.out.print("Phno: "+rs.getString("PHONE")+", ");
                    System.out.println();
                }
                System.out.println("At Location");
                rs.absolute(3);
                System.out.print("ID: "+rs.getInt("ID")+", ");
                System.out.print("Name: "+rs.getString("NAME")+", ");
                System.out.print("Phno: "+rs.getString("PHONE")+", ");
                System.out.println();

                // System.out.println("At Last");
                // rs.first();
                // System.out.print("ID: "+rs.getInt("ID")+", ");
                // System.out.print("Name: "+rs.getString("NAME")+", ");
                // System.out.print("Phno: "+rs.getString("PHONE")+", ");
                // System.out.println();

                System.out.println("Update Value using Result Set");
                rs.absolute(2);
                rs.updateString(2,"SRKR");
                rs.updateRow();
                System.out.println("Updated Row 2");

                System.out.println("Insert Row using result set");
                rs.moveToInsertRow();
                rs.updateInt(1,1213);
                rs.updateString(2,"Sandeep");
                rs.updateString(3,"0000000000");
                rs.insertRow();
                System.out.println("One Row is insterted");
            } else {
                System.out.println("Obtained ResultSet object is empty");
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}