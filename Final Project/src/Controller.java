import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Controller {

    private View view;
    private User currentUser;

    public Controller(View view) {
        this.view = view;

        view.addActionListenerLoginButton(new addActionListenerLoginButton());
        view.addActionListenerShowRegisterButton(new addActionListenerShowRegisterButton());
        view.addActionListenerRegisterButton(new addActionListenerRegisterButton());
        view.addActionListenerBackButton(new addActionListenerBackButton());
        view.addActionListenerCheckoutButton(new addActionListenerCheckoutButton());
        view.addActionListenerReturnButton(new addActionListenerReturnButton());
        view.addActionListenerAddButton(new addActionListenerAddButton());
        view.addActionListenerUpdateButton(new addActionListenerUpdateButton());
        view.addActionListenerRemoveButton(new addActionListenerRemovebutton());
        view.addActionListenerLogoutButton(new addActionListenerLogoutButton());
    }

    private boolean isAdmin() {
        return currentUser instanceof Admin;
    }

    private class addActionListenerLoginButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerShowRegisterButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerRegisterButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerBackButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerCheckoutButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerReturnButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerAddButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

    private class addActionListenerUpdateButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do laterr
        }
    }

    private class addActionListenerRemovebutton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // do later
        }
    }

    private class addActionListenerLogoutButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //do later
        }
    }

}
