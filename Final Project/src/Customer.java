public class Customer extends User{


    public Customer(int id, String username, String fullName) {
        super(id, username, fullName);
    }

    @Override
    public String getRole() {
        return "customer";
    }
}
