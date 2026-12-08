
import java.util.LinkedList;
import java.util.Scanner;

public class EmployeeAttendanceManagement {

    static LinkedList<Integer> employees = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);

    static void checkIn() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        if (employees.contains(id)) {
            System.out.println("Employee is already present!");
        } else {
            employees.add(id);
            System.out.println("Employee checked in successfully!");
        }
    }

    static void checkOut() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        if (employees.remove(Integer.valueOf(id))) {
            System.out.println("Employee checked out successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees are currently present.");
            return;
        }

        System.out.println("\nCurrently Available Employees:");

        for (int id : employees) {
            System.out.println("Employee ID: " + id);
        }
    }

    static void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        if (employees.contains(id)) {
            System.out.println("Employee " + id + " is PRESENT.");
        } else {
            System.out.println("Employee " + id + " is NOT PRESENT.");
        }
    }

    static void totalEmployees() {
        System.out.println("Total Employees Present: " + employees.size());
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== EMPLOYEE ATTENDANCE MANAGEMENT =====");
            System.out.println("1. Employee Check In");
            System.out.println("2. Employee Check Out");
            System.out.println("3. Display Available Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Total Employees Present");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkIn();
                    break;

                case 2:
                    checkOut();
                    break;

                case 3:
                    displayEmployees();
                    break;

                case 4:
                    searchEmployee();
                    break;

                case 5:
                    totalEmployees();
                    break;

                case 6:
                    System.out.println("Attendance Management Closed!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
