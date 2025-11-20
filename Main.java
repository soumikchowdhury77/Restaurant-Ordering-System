import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Auth auth = new Auth();
        Menu menu = new Menu();
        OrderStorage orderStorage = new OrderStorage();

        while (true) {
            System.out.println("\n=== Restaurant Ordering System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> auth.register(sc);
                case 2 -> {
                    User user = auth.login(sc);
                    if (user != null) {
                        if (user instanceof Admin admin) {
                            admin.adminMenu(orderStorage, sc);
                        } else if (user instanceof Customer customer) {
                            customer.customerMenu(menu, orderStorage, sc);
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
