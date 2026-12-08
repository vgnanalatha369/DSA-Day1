
import java.util.HashSet;
import java.util.Scanner;

public class OnlineExaminationRegistration {

    static HashSet<Integer> participants = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    static void registerStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (participants.add(id)) {
            System.out.println("Student registered successfully!");
        } else {
            System.out.println("Student already registered!");
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (participants.contains(id)) {
            System.out.println("Student is registered!");
        } else {
            System.out.println("Student is not registered!");
        }
    }

    static void cancelRegistration() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (participants.remove(id)) {
            System.out.println("Registration cancelled successfully!");
        } else {
            System.out.println("Student registration not found!");
        }
    }

    static void displayTotal() {
        System.out.println("Total Registered Participants: "
                + participants.size());
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== ONLINE EXAMINATION =====");
            System.out.println("1. Register Student");
            System.out.println("2. Search Registration");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Display Total Participants");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: registerStudent(); break;
                case 2: searchStudent(); break;
                case 3: cancelRegistration(); break;
                case 4: displayTotal(); break;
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
