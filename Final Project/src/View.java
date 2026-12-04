import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class View {

    private JFrame jFrame;
    private JPanel buttonPanel, mainPanel;
    private JTextArea outputArea;
    private JButton showButton;

    public View() {
        jFrame = new JFrame();
        mainPanel = new JPanel();
        buttonPanel = new JPanel();
        outputArea = new JTextArea();
        showButton = new JButton();

    }

    public void initializeUI() {
        buttonPanel.add(showButton);
        outputArea.setEditable(false);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(buttonPanel);

        jFrame.setLayout(new BorderLayout());
        jFrame.add(mainPanel, BorderLayout.CENTER);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.pack();
        jFrame.setVisible(true);
    }

    public void addActionListenerShowButton(ActionListener listener) {
        showButton.addActionListener(listener);
    }

    public void setOutputArea(String text) {
        outputArea.setText(text);
    }
}
