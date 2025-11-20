import java.util.*;

public class Order {
    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public void displayOrder() {
        if (items.isEmpty()) {
            System.out.println("No items in your order!");
            return;
        }

        System.out.println("\n=== Your Order ===");
        double total = 0;
        for (OrderItem item : items) {
            System.out.println(item);
            total += item.getSubtotal();
        }
        System.out.println("Total: Tk " + total);
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) total += item.getSubtotal();
        return total;
    }
}
