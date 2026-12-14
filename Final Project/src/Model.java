import javax.xml.crypto.Data;
import java.awt.image.DataBuffer;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class Model {

    private static Connection connection;
    private static Map<String, Function<ResultSet, User>> userCreate = new HashMap<>();

    public Model() {
        try {
            connection = DatabaseConnection.getConnection();
            System.out.println("successful connection");
            creatTableIfNotExists();

            userCreate.put("admin", Model::adminResultSet);
            userCreate.put("customer", Model::customerResultSet);

            boolean hasAdmin = false;
            for (User u : getAllUsers()) {
                if (u instanceof Admin) {
                    hasAdmin = true;
                }
            }
            if (!hasAdmin) {
                insertUser(new Admin(0, "admin", "System Administrator"), "admin123");
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    private void creatTableIfNotExists() {
        String users = """
                CREATE TABLE IF NOT EXISTS users(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT NOT NULL UNIQUE,
                password TEXT NOT NULL,
                full_name TEXT NOT NULL,
                role TEXT NOT NULL
                )
                """;
        String equipment = """
                CREATE TABLE IF NOT EXISTS equipment(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name NOT NULL,
                category NOT NULL,
                Available BOOLEAN NOT NULL DEFAULT 1,
                removed BOOLEAN NOT NULL DEFAULT 0
                )
                """;
        String checkouts = """
                CREATE TABLE IF NOT EXISTS checkouts(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER NOT NULL,
                equipment_id INTEGER NOT NULL,
                checkout_date TEXT NOT NULL,
                expected_return_date TEXT NOT NULL,
                actual_return_date TEXT
                )
                """;

        try {
            Statement statement = connection.createStatement();
            statement.execute(users);
            statement.execute(equipment);
            statement.execute(checkouts);
            System.out.println("Tables created or already exists");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static User login(String username, String password) {
        String cmdSelect = "SELECT * FROM users WHERE username = ? AND password = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdSelect);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return userCreate.get(resultSet.getString("role")).apply(resultSet);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void registerCustomer(String fullName, String username, String password) {
        if (fullName.isBlank() || username.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Username, password and full name required");
        }
        for (User u : getAllUsers()) {
            if (u.getUsername().equals(username.trim())) {
                throw new IllegalArgumentException("username already taken");
            }
        }
        insertUser(new Customer(0, username.trim(), fullName.trim()), password);
    }

    public static ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM users ORDER BY role, full_name");

            while (resultSet.next()) {
                users.add(userCreate.get(resultSet.getString("role")).apply(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return users;
    }

    private static void insertUser(User user, String password) {
        String cmdInsert = "INSERT INTO users(username, password, full_name, role) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdInsert);
            user.prepareInsertStatement(preparedStatement, password);
            preparedStatement.executeUpdate();
            System.out.println("inserted a user");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static User customerResultSet(ResultSet resultSet) {
        try {
            return new Customer(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("full_name"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static User adminResultSet(ResultSet resultSet) {
        try {
            return new Admin(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("full_name"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<Equipment> getAllEquipment() {
        return getEquipment("SELECT * FROM equipment WHERE removed = 0 ORDER BY name");
    }

    public static ArrayList<Equipment> getAvailableEquipment() {
        return getEquipment("SELECT * FROM equipment WHERE removed = 0 AND available = 1 ORDER BY name");
    }

    public static void addEquipment(String name, String category) {
        checkEquipmentInput(name, category);

        try {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO equipment (name, category) VALUES (?, ?)");
            preparedStatement.setString(1, name.trim());
            preparedStatement.setString(2, category.trim());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void updateEquipment(int id, String name, String category) {
        checkEquipmentInput(name, category);

        try {
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE equipment SET name = ?, category = ? WHERE id = ?");
            preparedStatement.setString(1, name.trim());
            preparedStatement.setString(2, category.trim());
            preparedStatement.setInt(3, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void removeEquipment(int id) {
        Equipment equipment = getEquipmentById(id);
        if (equipment == null) {
            throw new IllegalArgumentException("This equipment does not exist");
        }
        if (!equipment.isAvailable()) {
            throw new IllegalArgumentException("This equipment is already checked out");
        }

        try {
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE equipment SET removed = 1 WHERE id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Equipment getEquipmentById(int id) {
        ArrayList<Equipment> list = getEquipment("SELECT * FROM equipment WHERE removed = 0 AND id = " + id);
        return list.isEmpty() ? null : list.get(0);
    }

    public static void checkEquipmentInput(String name, String category) {
        if (name.isBlank() || category.isBlank()) {
            throw new IllegalArgumentException("Equipment needs name and category");
        }
    }

    private static ArrayList<Equipment> getEquipment(String cmdSelect) {
        ArrayList<Equipment> equipment = new ArrayList<>();

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(cmdSelect);

            while (resultSet.next()) {
                equipment.add(new Equipment(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("category"),
                        resultSet.getBoolean("available")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return equipment;
    }

    public static void checkout(User user, int equipmentId, LocalDate expectedReturnDate) {
        if (!expectedReturnDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("expected return date must be after today");
        }
        Equipment equipment = getEquipmentById(equipmentId);
        if (equipment == null) {
            throw new IllegalArgumentException("that equipment does not exist");
        }
        if (!equipment.isAvailable()) {
            throw new IllegalArgumentException("that equipment is already checked out");
        }

        try {
            PreparedStatement insert = connection.prepareStatement("INSERT INTO checkouts (user_id, equipment_id, checkout_date, expected_return_date) VALUES (?, ?, ?, ?)");
            insert.setInt(1, user.getId());
            insert.setInt(2, equipmentId);
            insert.setString(3, LocalDate.now().toString());
            insert.setString(4, expectedReturnDate.toString());
            insert.executeUpdate();

            PreparedStatement update = connection.prepareStatement("UPDATE equipment SET available = 0 WHERE id = ?");
            update.setInt(1, equipmentId);
            update.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void returnEquipment(User user, int checkoutId) {
        try {
            PreparedStatement select = connection.prepareStatement("SELECT * FROM checkouts WHERE id = ?");
            select.setInt(1, checkoutId);
            ResultSet resultSet = select.executeQuery();

            if (!resultSet.next()) {
                throw new IllegalArgumentException("this checkout does not exist");
            }
            if (resultSet.getInt("user_id") != user.getId()) {
                throw new IllegalArgumentException("you can only return equipment checkout out by you");
            }
            if (resultSet.getString("actual_return_date") != null) {
                throw new IllegalArgumentException("item has already been returned");
            }
            int equipmentId = resultSet.getInt("equipment_id");

            PreparedStatement updateCheckout = connection.prepareStatement("UPDATE checkouts SET actual_return_date = ? WHERE id = ?");
            updateCheckout.setString(1, LocalDate.now().toString());
            updateCheckout.setInt(2, checkoutId);
            updateCheckout.executeUpdate();

            PreparedStatement updateEquipment = connection.prepareStatement("UPDATE equipment SET available = 1 WHERE id = ?");
            updateEquipment.setInt(1, equipmentId);
            updateEquipment.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<Checkout> getCheckoutsForUser(int userId) {
        return getCheckouts("WHERE c.user_id = " + userId);
    }

    public static ArrayList<Checkout> getAllCheckouts() {
        return getCheckouts("");
    }

    public static ArrayList<Checkout> getCheckouts(String where) {
        ArrayList<Checkout> checkouts = new ArrayList<>();
        String cmdSelect = "SELECT c.*, u.full_name, e.name AS equipment_name FROM checkouts c "
                + "JOIN users u  ON  u.id = c.user_id JOIN equipment e ON e.id = c.equipment_id "
                + where + " ORDER BY c.id DESC";

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(cmdSelect);

            while (resultSet.next()) {
                String returned = resultSet.getString("actual_return_date");
                checkouts.add(new Checkout(
                        resultSet.getInt("id"),
                        resultSet.getInt("user_id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("equipment_name"),
                        LocalDate.parse(resultSet.getString("checkout_date")),
                        LocalDate.parse(resultSet.getString("expected_return_date")),
                        returned == null ? null : LocalDate.parse(returned)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return checkouts;
    }

}
