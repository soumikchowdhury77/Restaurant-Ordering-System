import java.io.*;

public class OrderStorage {
    private final String fileName = "orders.txt";

    public void saveOrder(Order order, String username) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write("Customer: " + username + "\n");
            for (OrderItem item : order.getItems()) {
                fw.write(item.toString() + "\n");
            }
            fw.write("Total: Tk " + order.getTotal() + "\n");
            fw.write("--------------------------\n");
        } catch (IOException e) {
            System.out.println("Error saving order!");
        }
    }

    public void displayOrders() {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("No orders found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("\n=== All Orders ===");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading orders!");
        }
    }
}
