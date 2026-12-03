import java.util.*;

public class InventoryManagement {

    // HashMap to store inventory items
    static HashMap<String, Item> inventory = new HashMap<>();

    // Item class
    static class Item {

        String itemCode;
        String itemName;
        double price;
        int quantity;

        // Constructor
        Item(String itemCode, String itemName,
             double price, int quantity) {

            this.itemCode = itemCode;
            this.itemName = itemName;
            this.price = price;
            this.quantity = quantity;
        }
    }

    // Method to add items
    public static void addItem(String code, String name,
                               double price, int quantity) {

        if (price < 0 || quantity < 0) {
            System.out.println("Invalid price or quantity.");
            return;
        }

        if (inventory.containsKey(code)) {
            System.out.println("Item code already exists!");
            return;
        }

        Item item = new Item(code, name, price, quantity);

        inventory.put(code, item);

        System.out.println("Item added successfully!");
    }

    // Method to display inventory
    public static void displayInventory() {

        System.out.println("\n========== Inventory ==========");

        System.out.printf("%-12s %-15s %-12s %-10s%n",
                "Item Code", "Item Name", "Price", "Quantity");

        for (Item item : inventory.values()) {

            System.out.printf("%-12s %-15s %-12.2f %-10d%n",
                    item.itemCode,
                    item.itemName,
                    item.price,
                    item.quantity);
        }
    }

    // Method to sort inventory by name
    public static void sortByName() {

        List<Item> items =
                new ArrayList<>(inventory.values());

        items.sort(Comparator.comparing(item -> item.itemName));

        System.out.println("\nSorted by Name:");

        for (Item item : items) {
            System.out.println(item.itemName
                    + " - Rs. " + item.price
                    + " - Quantity: " + item.quantity);
        }
    }

    // Method to sort inventory by price
    public static void sortByPrice() {

        List<Item> items =
                new ArrayList<>(inventory.values());

        items.sort(Comparator.comparingDouble(item -> item.price));

        System.out.println("\nSorted by Price:");

        for (Item item : items) {
            System.out.println(item.itemName
                    + " - Rs. " + item.price);
        }
    }

    // Method to sort inventory by quantity
    public static void sortByQuantity() {

        List<Item> items =
                new ArrayList<>(inventory.values());

        items.sort(Comparator.comparingInt(item -> item.quantity));

        System.out.println("\nSorted by Quantity:");

        for (Item item : items) {
            System.out.println(item.itemName
                    + " - Quantity: " + item.quantity);
        }
    }

    // Method to generate low-stock report
    public static void lowStockReport(int limit) {

        System.out.println("\n========== Low Stock Report ==========");

        boolean found = false;

        for (Item item : inventory.values()) {

            if (item.quantity < limit) {

                System.out.println(item.itemCode
                        + " - " + item.itemName
                        + " - Quantity: " + item.quantity);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock items found.");
        }
    }

    // Main method
    public static void main(String[] args) {

        // Adding sample inventory items
        addItem("P101", "Laptop", 55000, 10);
        addItem("P102", "Mouse", 500, 4);
        addItem("P103", "Keyboard", 1200, 15);
        addItem("P104", "Monitor", 12000, 2);
        addItem("P105", "Headphones", 2000, 8);

        // Display inventory
        displayInventory();

        // Sort by different properties
        sortByName();

        sortByPrice();

        sortByQuantity();

        // Generate low-stock report
        lowStockReport(5);
    }
}