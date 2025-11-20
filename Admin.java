import java.util.Scanner;

public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    public void adminMenu(OrderStorage storage, Scanner sc) {
        while (true) {
            System.out.println("\n=== Admin Panel ===");
            System.out.println("1. View All Orders");
            System.out.println("2. Logout");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> storage.displayOrders();
                case 2 -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
