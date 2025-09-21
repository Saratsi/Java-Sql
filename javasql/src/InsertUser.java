import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class InsertUser{
    public static void main(String[] args)
    {
        try(Connection conn = ConnectionDB.getConnection())
        {
           if(conn != null)
           {
               String sql = "INSERT INTO users (name,email) VALUES (?,?)";
               PreparedStatement stmt = conn.prepareStatement(sql);
               stmt.setString(1,"Nikos");
               stmt.setString(2,"nikos@gmail.com");
               //Returns how many rows where affected
               int rows = stmt.executeUpdate();
               System.out.println(rows + " User Inserted");
           }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
}