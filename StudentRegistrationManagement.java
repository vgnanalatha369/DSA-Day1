
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentRegistrationManagement {

    static LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (students.containsKey(id)) {
            System.out.println("Student ID already registered!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        students.put(id, name);
        System.out.println("Student registered successfully!");
    }

    static void removeStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (students.remove(id) != null) {
            System.out.println("Registration cancelled successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        if (students.containsKey(id)) {
            System.out.println("Student Name: " + students.get(id));
        } else {
            System.out.println("Student not found!");
        }
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No registrations available!");
            return;
        }

        System.out.println("Students in Registration Order:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey()
                    + " Name: " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT REGISTRATION MANAGEMENT =====");
            System.out.println("1. Add Registration");
            System.out.println("2. Remove Registration");
            System.out.println("3. Search Student");
            System.out.println("4. Display Registration Order");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: removeStudent(); break;
                case 3: searchStudent(); break;
                case 4: displayStudents(); break;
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
