import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class UpdateUser {
    public static void main(String[] args){

        try(Connection conn = ConnectionDB.getConnection())
        {
            String sql = "UPDATE users SET email = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,"newemail@gamil.com");
            stmt.setInt(2,1);
            int rows = stmt.executeUpdate();
            System.out.println(rows + " User updated");
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
}
