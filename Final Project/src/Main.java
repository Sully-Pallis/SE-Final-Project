import java.sql.Connection;

public class Main {

    public void main(String[] args) {
        View view = new View();
        Controller controller = new Controller(view);
        view.initializeUI();
    }

}
