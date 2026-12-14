import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Customer extends User{


    public Customer(int id, String username, String fullName) {
        super(id, username, fullName);
    }

    @Override
    public String getRole() {
        return "customer";
    }

    @Override
    public void prepareInsertStatement(PreparedStatement ps, String password) throws SQLException {
        ps.setString(1, getUsername());
        ps.setString(2, password);
        ps.setString(3, getFullName());
        ps.setString(4, "customer");
    }
}
