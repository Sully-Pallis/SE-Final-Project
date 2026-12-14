import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class View {

    public static final String Login = "login";
    public static final String Register = "register";
    public static final String Customer = "customer";
    public static final String Admin = "admin";

    private JFrame jFrame;
    private CardLayout cardLayout;
    private JPanel cards;
    private JLabel messageLabel;

    private JTextField loginUsernameField;
    private JPasswordField loginPasswordField;
    private JButton loginButton, showRegisterButton;

    private JTextField registerNameField, registerUsernameField;
    private JPasswordField registerPasswordField;
    private JButton registerButton, backButton;

    private JLabel customerLabel;
    private JButton customerLogoutButton, checkoutButton, returnButton;
    private DefaultTableModel availableModel, myCheckoutsModel;
    private JTable availableTable, myCheckoutsTable;
    private JTextField returnDateField;

    private JLabel adminLabel;
    private JButton adminLogoutButton, addButton, updateButton, removeButton;
    private DefaultTableModel equipmentModel, activityModel, usersModel;
    private JTable equipmentTable;
    private JTextField nameField, categoryField;

    public View() {
        jFrame = new JFrame("Equipment Checkout");
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);
        messageLabel = new JLabel(" ");

        loginUsernameField = new JTextField(15);
        loginPasswordField = new JPasswordField(15);
        loginButton = new JButton("Log In");
        showRegisterButton = new JButton("Create an Account");

        registerNameField = new JTextField(15);
        registerUsernameField = new JTextField(15);
        registerPasswordField = new JPasswordField(15);
        registerButton = new JButton("Create Account");
        backButton = new JButton("Back to Login");

        customerLabel = new JLabel();
        customerLogoutButton = new JButton("Log Out");
        checkoutButton = new JButton("Check Out Selected");
        returnButton = new JButton("Return Selected");
        availableModel = createTableModel("ID", "Name", "Category");
        myCheckoutsModel = createTableModel("Checkout ID", "Equipment", "Checked Out", "Due", "Returned");
        availableTable = new JTable(availableModel);
        myCheckoutsTable = new JTable(myCheckoutsModel);
        returnDateField = new JTextField(10);

        adminLabel = new JLabel();
        adminLogoutButton = new JButton("Log Out");
        addButton = new JButton("Add");
        updateButton = new JButton("Update Selected");
        removeButton = new JButton("Remove Selected");
        equipmentModel = createTableModel("ID", "Name", "Category", "Status");
        activityModel = createTableModel("Checkout ID", "Borrower", "Equipment", "Checked Out", "Due", "Returned");
        usersModel = createTableModel("ID", "Username", "Full Name", "Role");
        equipmentTable = new JTable(equipmentModel);
        nameField = new JTextField(12);
        categoryField = new JTextField(12);
    }

    public void initializeUI() {
        cards.add(buildLoginPanel(), Login);
        cards.add(buildRegisterPanel(), Register);
        cards.add(buildCustomerPanel(), Customer);
        cards.add(buildAdminPanel(), Admin);

        messageLabel.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        jFrame.setLayout(new BorderLayout());
        jFrame.add(cards, BorderLayout.CENTER);
        jFrame.add(messageLabel, BorderLayout.SOUTH);
        jFrame.setDefaultCloseOperation(jFrame.EXIT_ON_CLOSE);
        jFrame.setSize(800, 500);
        jFrame.setVisible(true);
    }

    private JPanel buildLoginPanel() {
        JPanel form = new JPanel(new GridLayout(0,2,5,5));
        form.add(new JLabel("Username:"));
        form.add(loginUsernameField);
        form.add(new JLabel("Password:"));
        form.add(loginPasswordField);
        form.add(loginButton);
        form.add(showRegisterButton);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.add(form);
        return panel;
    }

    private JPanel buildRegisterPanel() {
        JPanel form =  new JPanel(new GridLayout(0,2,5,5));
        form.add(new JLabel("Full Name: "));
        form.add(registerNameField);
        form.add(new JLabel("Username: "));
        form.add(registerUsernameField);
        form.add(new JLabel("Password: "));
        form.add(registerPasswordField);
        form.add(registerButton);
        form.add(backButton);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.add(form);
        return panel;
    }

    private JPanel buildCustomerPanel() {
        JPanel availableTab = new JPanel(new BorderLayout());
        availableTab.add(new JScrollPane(availableTable), BorderLayout.CENTER);
        JPanel checkoutRow = new JPanel();
        checkoutRow.add(new JLabel("Return by (yyyy-mm-dd):"));
        checkoutRow.add(returnDateField);
        checkoutRow.add(checkoutButton);
        availableTab.add(checkoutRow, BorderLayout.SOUTH);

        JPanel historyTab = new JPanel(new BorderLayout());
        historyTab.add(new JScrollPane(myCheckoutsTable), BorderLayout.CENTER);
        JPanel returnRow = new JPanel();
        returnRow.add(returnButton);
        historyTab.add(returnRow, BorderLayout.SOUTH);

        JTabbedPane tabs =  new JTabbedPane();
        tabs.addTab("Available Equipment", availableTab);
        tabs.addTab("My Checkouts", historyTab);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(buildTopBar(customerLabel, customerLogoutButton), BorderLayout.NORTH);
        panel.add(tabs, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildAdminPanel() {
        JPanel equipmentTab = new JPanel(new BorderLayout());
        equipmentTab.add(new JScrollPane(equipmentTable), BorderLayout.CENTER);
        JPanel formRow = new JPanel();
        formRow.add(new JLabel("Name:"));
        formRow.add(nameField);
        formRow.add(new JLabel("Category:"));
        formRow.add(categoryField);
        formRow.add(addButton);
        formRow.add(updateButton);
        formRow.add(removeButton);
        equipmentTab.add(formRow, BorderLayout.SOUTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Equipment", equipmentTab);
        tabs.addTab("Checkout Activity", new JScrollPane(new JTable(activityModel)));
        tabs.addTab("Borrowers", new JScrollPane(new JTable(usersModel)));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(buildTopBar(adminLabel, adminLogoutButton), BorderLayout.NORTH);
        panel.add(tabs, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildTopBar(JLabel label, JButton logoutButton) {
        JPanel bar =  new JPanel(new BorderLayout());
        bar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        bar.add(label, BorderLayout.WEST);
        bar.add(logoutButton, BorderLayout.EAST);
        return bar;
    }

    private DefaultTableModel createTableModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private int getSelectedId(JTable table) {
        int row = table.getSelectedRow();
        return row < 0 ? -1 : (int) table.getValueAt(row, 0);
    }

    public void showCard(String name) {
        cardLayout.show(cards, name);
        messageLabel.setText(" ");
    }

    public void showError(String error) {
        messageLabel.setForeground(Color.RED);
        messageLabel.setText(error);
    }

    public void showMessage(String message) {
        messageLabel.setForeground(Color.GREEN);
        messageLabel.setText(message);
    }

    public void setCustomerName(String name) {
        customerLabel.setText("Logged in as " + name);
    }

    public void setAdminName(String name) {
        adminLabel.setText("Administrator: " + name);
    }

    public void setAvailableEquipment(ArrayList<Equipment> list) {
        availableModel.setRowCount(0);
        for (Equipment e : list) {
            availableModel.addRow(new Object[]{e.getId(), e.getItemName(), e.getCategory()});
        }
    }

    public void setMyCheckouts(ArrayList<Checkout> list) {
        myCheckoutsModel.setRowCount(0);
        for (Checkout c : list) {
            myCheckoutsModel.addRow(new Object[]{c.getId(), c.getEquipmentName(), c.getCheckoutTime(),
                    c.getExpectedReturnDate(), c.isReturned() ? c.getActualReturnDate() : "Not Returned"});
        }
    }

    public void setAllEquipment(ArrayList<Equipment> list) {
        equipmentModel.setRowCount(0);
        for (Equipment e : list) {
            equipmentModel.addRow(new Object[]{e.getId(), e.getItemName(), e.getCategory(),
            e.isAvailable() ? "Available" : "Checked Out"});
        }
    }

    public void setAllCheckouts(ArrayList<Checkout> list) {
        activityModel.setRowCount(0);
        for (Checkout c : list) {
            activityModel.addRow(new Object[]{c.getId(), c.getBorrowerName(), c.getEquipmentName(),
            c.getCheckoutTime(), c.getExpectedReturnDate(), c.isReturned() ? c.getActualReturnDate() : "Not Returned"});
        }
    }

    public void setUsers(ArrayList<User> list) {
        usersModel.setRowCount(0);
        for (User u : list) {
            usersModel.addRow(new Object[]{u.getId(), u.getUsername(), u.getFullName(), u.getRole()});
        }
    }

    public String getLoginUsername() {
        return loginUsernameField.getText();
    }

    public String getLoginPassword() {
        return new String(loginPasswordField.getPassword());
    }

    public String getRegisterName() {
        return registerNameField.getText();
    }

    public String getRegisterUsername() {
        return registerUsernameField.getText();
    }

    public String getRegisterPassword() {
        return new String(registerPasswordField.getPassword());
    }

    public String getReturnDate() {
        return returnDateField.getText();
    }

    public void setReturnDate(String date) {
        returnDateField.setText(date);
    }

    public String getEquipmentName() {
        return nameField.getText();
    }

    public String getEquipmentCategory() {
        return categoryField.getText();
    }

    public int  getSelectedAvailableId() {
        return getSelectedId(availableTable);
    }

    public int getSelectedCheckoutId() {
        return getSelectedId(myCheckoutsTable);
    }

    public int getSelectedEquipmentId() {
        return getSelectedId(equipmentTable);
    }

    public void clearForms() {
        loginUsernameField.setText("");
        loginPasswordField.setText("");
        registerNameField.setText("");
        registerUsernameField.setText("");
        registerPasswordField.setText("");
        nameField.setText("");
        categoryField.setText("");
    }

    public void addActionListenerLoginButton(ActionListener listener) {
        loginButton.addActionListener(listener);
    }

    public void addActionListenerShowRegisterButton(ActionListener listener) {
        showRegisterButton.addActionListener(listener);
    }

    public void addActionListenerRegisterButton(ActionListener listener) {
        registerButton.addActionListener(listener);
    }

    public void addActionListenerBackButton(ActionListener listener) {
        backButton.addActionListener(listener);
    }

    public void addActionListenerCheckoutButton(ActionListener listener) {
        checkoutButton.addActionListener(listener);
    }

    public void addActionListenerReturnButton(ActionListener listener) {
        returnButton.addActionListener(listener);
    }

    public void addActionListenerAddButton(ActionListener listener) {
        addButton.addActionListener(listener);
    }

    public void addActionListenerUpdateButton(ActionListener listener) {
        updateButton.addActionListener(listener);
    }

    public void addActionListenerRemoveButton(ActionListener listener) {
        removeButton.addActionListener(listener);
    }

    public void addActionListenerLogoutButton(ActionListener listener) {
        customerLogoutButton.addActionListener(listener);
        adminLogoutButton.addActionListener(listener);
    }
}
