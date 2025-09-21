import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;



public class DeleteUser {
    public static void main(String[] args){

        try(Connection conn = ConnectionDB.getConnection())
        {
            if(conn != null)
            {
                String sql = "DELETE FROM users WHERE id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1,1);
                int rows = stmt.executeUpdate();
                System.out.println(rows + " User Deleted");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
}
