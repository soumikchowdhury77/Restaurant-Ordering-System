import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private Auth auth;

    public RegisterFrame(Auth auth) {
        this.auth = auth;

        setTitle("Register");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Username:"));
        JTextField usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        JPasswordField passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back");
        panel.add(registerButton);
        panel.add(backButton);

        add(panel);

        registerButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            auth.registerGUI(username, password);
            JOptionPane.showMessageDialog(this, "Registration successful!");
        });

        backButton.addActionListener(e -> {
            dispose();
            new LoginFrame(auth).setVisible(true);
        });
    }
}
