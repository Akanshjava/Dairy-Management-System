import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {
    public Admin getAdminByUsername(String username){
        String query = "SELECT * FROM Admins WHERE username = ?";
        try(
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);){


            ps.setString(1, username);

        try(ResultSet rs = ps.executeQuery();) {

            if (rs.next()) {

                int id = rs.getInt("admin_id");
                String name = rs.getString("username");
                String hash = rs.getString("password_hash");

                Admin admin = new Admin(name, hash);
                return admin;
            }
        }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
