import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private Auth auth;

    public LoginFrame(Auth auth) {
        this.auth = auth;

        setTitle("Restaurant Ordering System - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);

        
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            User user = auth.loginGUI(username, password);

            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();

                if (user instanceof Admin admin) {
                    new AdminFrame(admin).setVisible(true);
                } else if (user instanceof Customer customer) {
                    new CustomerFrame(customer).setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials!");
            }
        });

        
        registerButton.addActionListener(e -> {
            dispose();
            new RegisterFrame(auth).setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Auth auth = new Auth();
            new LoginFrame(auth).setVisible(true);
        });
    }
}
