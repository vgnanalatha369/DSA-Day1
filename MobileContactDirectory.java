
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MobileContactDirectory {

    static HashMap<String, String> contacts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addContact() {
        System.out.print("Enter Contact Name: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.println("Contact already exists!");
            return;
        }

        System.out.print("Enter Mobile Number: ");
        String number = sc.nextLine();

        contacts.put(name, number);
        System.out.println("Contact added successfully!");
    }

    static void searchContact() {
        System.out.print("Enter Contact Name: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.println("Mobile Number: " + contacts.get(name));
        } else {
            System.out.println("Contact not found!");
        }
    }

    static void updateContact() {
        System.out.print("Enter Contact Name: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.print("Enter New Mobile Number: ");
            String number = sc.nextLine();

            contacts.put(name, number);
            System.out.println("Mobile number updated successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    static void deleteContact() {
        System.out.print("Enter Contact Name: ");
        String name = sc.nextLine();

        if (contacts.remove(name) != null) {
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    static void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available!");
            return;
        }

        System.out.println("Contact Directory:");

        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

    static void checkContact() {
        System.out.print("Enter Contact Name: ");
        String name = sc.nextLine();

        if (contacts.containsKey(name)) {
            System.out.println("Contact already exists!");
        } else {
            System.out.println("Contact does not exist!");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MOBILE CONTACT DIRECTORY =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Mobile Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display All Contacts");
            System.out.println("6. Check Existing Contact");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addContact(); break;
                case 2: searchContact(); break;
                case 3: updateContact(); break;
                case 4: deleteContact(); break;
                case 5: displayContacts(); break;
                case 6: checkContact(); break;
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
