import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {
    private Admin admin;

    public AdminFrame(Admin admin) {
        this.admin = admin;

        setTitle("Admin Panel");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea("Welcome, " + admin.getUsername() + "\nAll orders will appear here soon...");
        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}
