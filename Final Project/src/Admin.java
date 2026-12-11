public class Admin extends User {

    public Admin(int id, String username, String fullName) {
        super(id, username, fullName);
    }

    @Override
    public String getRole() {
        return "admin";
    }


}
