import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerFrame extends JFrame {
    private Customer customer;

    public CustomerFrame(Customer customer) {
        this.customer = customer;

        setTitle("Customer Menu");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));

        
        JLabel welcomeLabel = new JLabel("Welcome, " + customer.getUsername() + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(0, 1, 10, 10));

        
        String[] menuItems = {
            "Burger - $5.99",
            "Pizza - $8.49",
            "Pasta - $6.99",
            "Fried Chicken - $7.49",
            "Soft Drink - $1.99"
        };

        
        for (String item : menuItems) {
            JButton button = new JButton("Order " + item);
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JOptionPane.showMessageDialog(
                        CustomerFrame.this,
                        "You ordered: " + item,
                        "Order Confirmation",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            });
            menuPanel.add(button);
        }

        panel.add(menuPanel, BorderLayout.CENTER);

        
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); 
                new LoginFrame(new Auth()).setVisible(true); 
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(logoutButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        
        add(panel);
    }
}
