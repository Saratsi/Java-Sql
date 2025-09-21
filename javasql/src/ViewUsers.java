import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewUsers{
    public static void main(String[] args){

        try(Connection conn = ConnectionDB.getConnection())
        {
            if(conn != null)
            {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM users");

                while(rs.next())
                {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    System.out.println(id + " | " + name +  " | " + email);
                }
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
}
