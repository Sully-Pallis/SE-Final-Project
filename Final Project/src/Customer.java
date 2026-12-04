import java.util.ArrayList;
public class Customer {

    private String name;
    static ArrayList<String> history;
    static ArrayList<Customer> allCustomers = new ArrayList<>();

    static public ArrayList<Customer> getAllCustomers() {
        return allCustomers;
    }

    static public ArrayList<String> getHistory() {
        return history;
    }

    public String getName() {
        return name;
    }

    public void borrowItem() {
        //maybe move into equipment
    }

    public void returnItem() {
        //maybe move to equipment
    }

    public static String showAllCustomers(ArrayList<Customer> cust) {
        String customers = "";
        for (Customer c : cust) {
            customers = customers + c.getName() + "\n";
        }

        return customers;
    }

}
