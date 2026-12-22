import org.mindrot.jbcrypt.BCrypt;

public class LoginService {
    public boolean login(String username, String password) {
        AdminDAO adminDAO = new AdminDAO();
        Admin admin = adminDAO.getAdminByUsername(username);

        if (admin == null) {
            return false;
        }

        return BCrypt.checkpw(password, admin.getPasswordHash());

    }
}
