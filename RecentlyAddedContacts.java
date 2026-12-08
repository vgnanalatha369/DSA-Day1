
import java.util.LinkedHashSet;
import java.util.Scanner;

public class RecentlyAddedContacts {

    static LinkedHashSet<String> contacts = new LinkedHashSet<>();
    static Scanner sc = new Scanner(System.in);

    static void addContact() {
        System.out.print("Enter Contact Name: ");
        String name = sc.nextLine();

        if (contacts.add(name)) {
            System.out.println("Contact added successfully!");
        } else {
            System.out.println("Contact already exists!");
        }
    }

    static void removeContact() {
        System.out.print("Enter Contact Name to Remove: ");
        String name = sc.nextLine();

        if (contacts.remove(name)) {
            System.out.println("Contact removed successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    static void searchContact() {
        System.out.print("Enter Contact Name to Search: ");
        String name = sc.nextLine();

        if (contacts.contains(name)) {
            System.out.println("Contact found!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    static void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available!");
            return;
        }

        System.out.println("Contacts in Insertion Order:");

        for (String name : contacts) {
            System.out.println(name);
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CONTACT MANAGEMENT =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Remove Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addContact(); break;
                case 2: removeContact(); break;
                case 3: searchContact(); break;
                case 4: displayContacts(); break;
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
