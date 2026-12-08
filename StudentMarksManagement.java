
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarksManagement {

    static HashMap<String, Double> students = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (students.containsKey(name)) {
            System.out.println("Student already exists!");
            return;
        }

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        students.put(name, marks);
        System.out.println("Student marks added successfully!");
    }

    static void updateMarks() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (students.containsKey(name)) {
            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                return;
            }

            students.put(name, marks);
            System.out.println("Marks updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void searchMarks() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (students.containsKey(name)) {
            System.out.println("Marks: " + students.get(name));
        } else {
            System.out.println("Student not found!");
        }
    }

    static void highestMarks() {
        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        String topper = "";
        double highest = -1;

        for (Map.Entry<String, Double> entry : students.entrySet()) {
            if (entry.getValue() > highest) {
                highest = entry.getValue();
                topper = entry.getKey();
            }
        }

        System.out.println("Highest Scoring Student: " + topper);
        System.out.println("Highest Marks: " + highest);
    }

    static void averageMarks() {
        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        double total = 0;

        for (double marks : students.values()) {
            total += marks;
        }

        System.out.println("Average Marks: " + total / students.size());
    }

    static void displayPassedStudents() {
        boolean found = false;

        System.out.println("Students Who Passed:");

        for (Map.Entry<String, Double> entry : students.entrySet()) {
            if (entry.getValue() >= 35) {
                System.out.println(entry.getKey() + " - " + entry.getValue());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed!");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT MARKS MANAGEMENT =====");
            System.out.println("1. Add Student Marks");
            System.out.println("2. Update Marks");
            System.out.println("3. Search Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addStudent(); break;
                case 2: updateMarks(); break;
                case 3: searchMarks(); break;
                case 4: highestMarks(); break;
                case 5: averageMarks(); break;
                case 6: displayPassedStudents(); break;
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
