import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JFrame {
    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanel() {
        setTitle("Student Registration");
        setSize(400, 300);

        mainPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel title = new JLabel("Student Registration", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(30, 90, 190));
        username = new JTextField();
        password = new JPasswordField();
        loginButton = new JButton("Login");
        exitButton = new JButton("Exit");
        mainPanel.add(title);
        mainPanel.add(new JLabel("Username"));
        mainPanel.add(username);
        mainPanel.add(new JLabel("Password"));
        mainPanel.add(password);
        mainPanel.add(loginButton);
        mainPanel.add(exitButton);
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            // admin admin
            String usernameInput = username.getText();
            String passwordInput = password.getText();

            if (usernameInput.equals("admin") && passwordInput.equals("admin")) {
                this.dispose();
                new StudentsPanel();
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}