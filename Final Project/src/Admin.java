import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Admin extends User {

    public Admin(int id, String username, String fullName) {
        super(id, username, fullName);
    }

    @Override
    public String getRole() {
        return "admin";
    }

    @Override
    public void prepareInsertStatement(PreparedStatement ps, String password) throws SQLException {
        ps.setString(1, getUsername());
        ps.setString(2, password);
        ps.setString(3, getFullName());
        ps.setString(4, "admin");
    }
}
