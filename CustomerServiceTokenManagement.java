
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CustomerServiceTokenManagement {

    static Queue<String> tokens = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);

    static void addToken() {
        System.out.print("Enter Customer Name or Token ID: ");
        String token = sc.nextLine();

        tokens.offer(token);

        System.out.println("Customer token added successfully!");
    }

    static void processCustomer() {
        if (tokens.isEmpty()) {
            System.out.println("No pending customers!");
            return;
        }

        String processed = tokens.poll();

        System.out.println("Processing Customer: " + processed);
        System.out.println("Customer processed successfully!");
    }

    static void displayNextCustomer() {
        if (tokens.isEmpty()) {
            System.out.println("No pending customers!");
        } else {
            System.out.println("Next Customer: " + tokens.peek());
        }
    }

    static void displayPendingTokens() {
        if (tokens.isEmpty()) {
            System.out.println("No pending tokens!");
            return;
        }

        System.out.println("Pending Customer Tokens:");

        for (String token : tokens) {
            System.out.println(token);
        }
    }

    static void totalPendingCustomers() {
        System.out.println("Total Pending Customers: " + tokens.size());
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CUSTOMER SERVICE TOKEN MANAGEMENT =====");
            System.out.println("1. Add Customer Token");
            System.out.println("2. Process Customer");
            System.out.println("3. Display Next Customer");
            System.out.println("4. Display All Pending Tokens");
            System.out.println("5. Display Total Pending Customers");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addToken(); break;
                case 2: processCustomer(); break;
                case 3: displayNextCustomer(); break;
                case 4: displayPendingTokens(); break;
                case 5: totalPendingCustomers(); break;
                case 6:
                    System.out.println("Application Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
