
import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private String productName;
    private double price;
    private int quantity;

    Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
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

    public double getTotalPrice() {
        return price * quantity;
    }

    public void display() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + getTotalPrice());
        System.out.println("---------------------------");
    }
}

public class ShoppingCartManagement {

    static ArrayList<Product> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addProduct() {
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        for (Product p : cart) {
            if (p.getProductName().equalsIgnoreCase(name)) {
                System.out.println("Product already exists in cart!");
                return;
            }
        }

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (price <= 0 || quantity <= 0) {
            System.out.println("Price and quantity must be positive!");
            return;
        }

        cart.add(new Product(name, price, quantity));

        System.out.println("Product added successfully!");
    }

    static void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Shopping cart is empty!");
            return;
        }

        System.out.println("\n===== SHOPPING CART =====");

        for (Product p : cart) {
            p.display();
        }

        calculateTotal();
    }

    static void removeProduct() {
        sc.nextLine();

        System.out.print("Enter Product Name to Remove: ");
        String name = sc.nextLine();

        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).getProductName().equalsIgnoreCase(name)) {
                cart.remove(i);
                System.out.println("Product removed successfully!");
                return;
            }
        }

        System.out.println("Product not found!");
    }

    static void updateQuantity() {
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        for (Product p : cart) {
            if (p.getProductName().equalsIgnoreCase(name)) {
                System.out.print("Enter New Quantity: ");
                int quantity = sc.nextInt();

                if (quantity <= 0) {
                    System.out.println("Quantity must be positive!");
                    return;
                }

                p.setQuantity(quantity);

                System.out.println("Quantity updated successfully!");
                return;
            }
        }

        System.out.println("Product not found!");
    }

    static void calculateTotal() {
        double total = 0;

        for (Product p : cart) {
            total += p.getTotalPrice();
        }

        System.out.println("Total Cart Amount: Rs. " + total);
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== SHOPPING CART MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Display Shopping Cart");
            System.out.println("5. Calculate Total Amount");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    removeProduct();
                    break;

                case 3:
                    updateQuantity();
                    break;

                case 4:
                    displayCart();
                    break;

                case 5:
                    calculateTotal();
                    break;

                case 6:
                    System.out.println("Thank you for shopping!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
