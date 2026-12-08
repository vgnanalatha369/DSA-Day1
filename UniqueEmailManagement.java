
import java.util.HashSet;
import java.util.Scanner;

public class UniqueEmailManagement {

    static HashSet<String> emails = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    static void addEmail() {
        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();

        if (emails.add(email)) {
            System.out.println("Email added successfully!");
        } else {
            System.out.println("Email already exists!");
        }
    }

    static void searchEmail() {
        System.out.print("Enter Email to Search: ");
        String email = sc.nextLine();

        if (emails.contains(email)) {
            System.out.println("Email found!");
        } else {
            System.out.println("Email not found!");
        }
    }

    static void removeEmail() {
        System.out.print("Enter Email to Remove: ");
        String email = sc.nextLine();

        if (emails.remove(email)) {
            System.out.println("Email removed successfully!");
        } else {
            System.out.println("Email not found!");
        }
    }

    static void displayEmails() {
        if (emails.isEmpty()) {
            System.out.println("No emails available!");
            return;
        }

        System.out.println("Unique Email Addresses:");

        for (String email : emails) {
            System.out.println(email);
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== UNIQUE EMAIL MANAGEMENT =====");
            System.out.println("1. Add Email");
            System.out.println("2. Search Email");
            System.out.println("3. Remove Email");
            System.out.println("4. Display All Emails");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addEmail(); break;
                case 2: searchEmail(); break;
                case 3: removeEmail(); break;
                case 4: displayEmails(); break;
                case 5:
                    System.out.println("Application Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
