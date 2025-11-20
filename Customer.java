import java.util.Scanner;

public class Customer extends User {
    public Customer(String username, String password) {
        super(username, password);
    }

    public void customerMenu(Menu menu, OrderStorage storage, Scanner sc) {
        Order order = new Order();

        while (true) {
            System.out.println("\n=== Customer Menu ===");
            System.out.println("1. View Menu");
            System.out.println("2. Add Item to Order");
            System.out.println("3. Checkout");
            System.out.println("4. Logout");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> menu.displayMenu();
                case 2 -> {
                    menu.displayMenu();
                    System.out.print("Enter Food ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        sc.nextLine();
                        continue;
                    }
                    int id = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        sc.nextLine();
                        continue;
                    }
                    int qty = sc.nextInt();
                    sc.nextLine();

                    FoodItem item = menu.getItemById(id);
                    if (item != null) {
                        order.addItem(new OrderItem(item, qty));
                        System.out.println("Item added!");
                    } else {
                        System.out.println("Invalid item ID.");
                    }
                }
                case 3 -> {
                    order.displayOrder();
                    storage.saveOrder(order, username);
                    System.out.println("Order placed successfully!");
                    return;
                }
                case 4 -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
