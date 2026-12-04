import java.util.ArrayList;

public class Model {

    private static ArrayList<Equipment> equipment = new ArrayList<>();
    private static ArrayList<Customer> customers = new ArrayList<>();

    public static ArrayList<Customer> getAllCustomers() {
        System.out.println("pretend this is all the users");
        return customers;
    }
}
