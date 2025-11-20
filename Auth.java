import java.io.*;
import java.util.*;
public class Auth {
    private final String fileName = "users.txt";
    public void register(Scanner sc) {
        try {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            if (userExists(username)) {
                System.out.println("Username already exists!");
                return;
            }
            try (FileWriter fw = new FileWriter(fileName, true)) {
                fw.write(username + "," + password + ",customer\n");
                System.out.println("Registration successful!");
            }
        } catch (IOException e) {
            System.out.println("Error saving user!");
        }
    }
    public User login(Scanner sc) {
        try {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            if (username.equals("admin") && password.equals("admin")) {
                System.out.println("Admin login successful!");
                return new Admin(username, password);
            }
            File file = new File(fileName);
            if (!file.exists()) {
                System.out.println("No registered users found!");
                return null;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts[0].equals(username) && parts[1].equals(password)) {
                        System.out.println("Login successful!");
                        return new Customer(username, password);
                    }
                }
            }
            System.out.println("Invalid credentials!");
        } catch (IOException e) {
            System.out.println("Error reading user data!");
        }
        return null;
    }
    private boolean userExists(String username) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) return false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(username + ",")) return true;
            }
        }
        return false;
    }
    public User loginGUI(String username, String password) {
    if (username.equals("admin") && password.equals("admin")) {
        return new Admin(username, password);
    }

    try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts[0].equals(username) && parts[1].equals(password)) {
                return new Customer(username, password);
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading users file.");
    }
    return null;
}

public void registerGUI(String username, String password) {
    try (FileWriter fw = new FileWriter("users.txt", true)) {
        fw.write(username + "," + password + ",customer\n");
    } catch (IOException e) {
        System.out.println("Error saving user!");
    }
}

}
