import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class Controller {

    private View view;
    private Model model;
    private User currentUser;

    public Controller(View view) {
        this.view = view;
        this.model = new Model();

        view.addActionListenerLoginButton(new addActionListenerLoginButton());
        view.addActionListenerShowRegisterButton(new addActionListenerShowRegisterButton());
        view.addActionListenerRegisterButton(new addActionListenerRegisterButton());
        view.addActionListenerBackButton(new addActionListenerBackButton());
        view.addActionListenerCheckoutButton(new addActionListenerCheckoutButton());
        view.addActionListenerReturnButton(new addActionListenerReturnButton());
        view.addActionListenerAddButton(new addActionListenerAddButton());
        view.addActionListenerUpdateButton(new addActionListenerUpdateButton());
        view.addActionListenerRemoveButton(new addActionListenerRemoveButton());
        view.addActionListenerLogoutButton(new addActionListenerLogoutButton());
    }

    private boolean isAdmin() {
        return currentUser instanceof Admin;
    }

    private boolean isCustomer() {
        return currentUser instanceof Customer;
    }

    private void refreshCustomer() {
        view.setAvailableEquipment(Model.getAvailableEquipment());
        view.setMyCheckouts(Model.getCheckoutsForUser(currentUser.getId()));
    }

    private void refreshAdmin() {
        view.setAllEquipment(Model.getAllEquipment());
        view.setAllCheckouts(Model.getAllCheckouts());
        view.setUsers(Model.getAllUsers());
    }

    private class addActionListenerLoginButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            User user = Model.login(view.getLoginUsername(), view.getLoginPassword());
            if (user == null) {
                view.showError("invalid username or password");
                return;
            }
            currentUser = user;
            view.clearForms();
            if (isAdmin()) {
                view.setAdminName(user.getFullName());
                refreshAdmin();
                view.showCard(View.Admin);
            } else {
                view.setCustomerName(user.getFullName());
                view.setReturnDate(LocalDate.now().plusDays(7).toString());
                refreshCustomer();
                view.showCard(View.Customer);
            }
        }
    }

    private class addActionListenerShowRegisterButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.showCard(View.Register);
        }
    }

    private class addActionListenerRegisterButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                Model.registerCustomer(view.getRegisterName(), view.getRegisterUsername(), view.getRegisterPassword());
                view.clearForms();
                view.showCard(View.Login);
                view.showMessage("account created. login now available");
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
        }
    }

    private class addActionListenerBackButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.clearForms();
            view.showCard(View.Login);
        }
    }

    private class addActionListenerLogoutButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            currentUser = null;
            view.clearForms();
            view.showCard(View.Login);
        }
    }

    private class addActionListenerCheckoutButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!isCustomer()) {
                view.showError("only customers can checkout");
                return;
            }
            int equipmentId = view.getSelectedAvailableId();
            if (equipmentId < 0) {
                view.showError("select equipment to checkout");
                return;
            }
            try {
                LocalDate returnDate = LocalDate.parse(view.getReturnDate().trim());
                Model.checkout(currentUser, equipmentId, returnDate);
                view.showMessage("checked out. return by " + returnDate);
            } catch (DateTimeParseException ex) {
                view.showError("enter return date in yyyy-mm-dd format");
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
            refreshCustomer();
        }
    }

    private class addActionListenerReturnButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!isCustomer()) {
                view.showError("only customers can return equipment");
                return;
            }
            int checkoutId = view.getSelectedCheckoutId();
            if (checkoutId < 0) {
                view.showError("select the equipment you want to return");
            }
            try {
                Model.returnEquipment(currentUser, checkoutId);
                view.showMessage("returned");
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
            refreshCustomer();
        }
    }

    private class addActionListenerAddButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!isAdmin()) {
                view.showError("only admins can add equipment");
                return;
            }
            try {
                Model.addEquipment(view.getEquipmentName(), view.getEquipmentCategory());
                view.showMessage("equipment added");
                view.clearForms();
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
            refreshAdmin();
        }
    }

    private class addActionListenerUpdateButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!isAdmin()) {
                view.showError("only admins can update equipment");
                return;
            }
            int id = view.getSelectedEquipmentId();
            if (id < 0) {
                view.showError("select equipment to edit");
                return;
            }
            try {
                Model.updateEquipment(id, view.getEquipmentName(), view.getEquipmentCategory());
                view.showMessage("equipment updated");
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
            refreshAdmin();
        }
    }

    private class addActionListenerRemoveButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!isAdmin()) {
                view.showError("only admins can remove equipment");
                return;
            }
            int id = view.getSelectedEquipmentId();
            if (id < 0) {
                view.showError("select equipment to remove");
                return;
            }
            try {
                Model.removeEquipment(id);
                view.showMessage("equipment removed");
                view.clearForms();
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            }
            refreshAdmin();
        }
    }


}
