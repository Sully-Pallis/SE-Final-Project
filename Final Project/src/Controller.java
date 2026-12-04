import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Controller {

    private  View view;
    private Model model;

    public Controller(View view) {
        this.view = view;
        this.model = new Model();

        view.addActionListenerShowButton(new addActionListenerShowButton());

    }

    private class addActionListenerShowButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            ArrayList<Customer> customer = Model.getAllCustomers();
            view.setOutputArea(Customer.showAllCustomers(customer));
        }
    }
}
