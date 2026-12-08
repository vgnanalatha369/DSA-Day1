
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Product {
    private String name;
    private double price;
    private int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getValue() {
        return price * quantity;
    }

    public void display(int id) {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Stock Quantity: " + quantity);
        System.out.println("Product Value: Rs. " + getValue());
        System.out.println("-------------------------");
    }
}

public class ProductInventoryManagement {

    static HashMap<Integer, Product> products = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (products.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int quantity = sc.nextInt();

        if (price < 0 || quantity < 0) {
            System.out.println("Price and quantity cannot be negative!");
            return;
        }

        products.put(id, new Product(name, price, quantity));
        System.out.println("Product added successfully!");
    }

    static void updateStock() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = products.get(id);

        if (p != null) {
            System.out.print("Enter New Stock Quantity: ");
            int quantity = sc.nextInt();

            if (quantity < 0) {
                System.out.println("Quantity cannot be negative!");
                return;
            }

            p.setQuantity(quantity);
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    static void searchProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = products.get(id);

        if (p != null) {
            p.display(id);
        } else {
            System.out.println("Product not found!");
        }
    }

    static void displayLowStock() {
        boolean found = false;

        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            if (entry.getValue().getQuantity() < 10) {
                entry.getValue().display(entry.getKey());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products have stock below 10.");
        }
    }

    static void totalInventoryValue() {
        double total = 0;

        for (Product p : products.values()) {
            total += p.getValue();
        }

        System.out.println("Total Inventory Value: Rs. " + total);
    }

    static void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            entry.getValue().display(entry.getKey());
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== PRODUCT INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. Search Product");
            System.out.println("4. Display Low Stock Products");
            System.out.println("5. Calculate Total Inventory Value");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: updateStock(); break;
                case 3: searchProduct(); break;
                case 4: displayLowStock(); break;
                case 5: totalInventoryValue(); break;
                case 6: displayAllProducts(); break;
                case 7:
                    System.out.println("Application Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
