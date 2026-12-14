import java.sql.PreparedStatement;
import java.sql.SQLException;

public abstract class User {

    private int id;
    private String username;
    private String fullName;

    public User(int id, String username, String fullName) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
    }

    public abstract String getRole();

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public abstract void prepareInsertStatement(PreparedStatement ps, String password) throws SQLException;

    @Override
    public String toString() {
        return fullName + " (" + username + ", " + fullName + ")";
    }
}
