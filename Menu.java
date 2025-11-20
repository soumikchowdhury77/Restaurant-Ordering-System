import java.util.*;

public class Menu {
    private List<FoodItem> items = new ArrayList<>();

    public Menu() {
        items.add(new FoodItem(1, "Burger", 150));
        items.add(new FoodItem(2, "Pizza", 300));
        items.add(new FoodItem(3, "Pasta", 250));
        items.add(new FoodItem(4, "Coffee", 120));
        items.add(new FoodItem(5, "Ice Cream", 100));
    }

    public void displayMenu() {
        System.out.println("\n=== Menu ===");
        for (FoodItem item : items) {
            System.out.println(item.getId() + ". " + item.getName() + " - Tk " + item.getPrice());
        }
    }

    public FoodItem getItemById(int id) {
        for (FoodItem item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }
}
