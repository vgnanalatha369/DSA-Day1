
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

class Patient {
    int patientId;
    String name;
    int priority;

    Patient(int patientId, String name, int priority) {
        this.patientId = patientId;
        this.name = name;
        this.priority = priority;
    }

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);

        if (priority == 1) {
            System.out.println("Priority: Critical");
        } else if (priority == 2) {
            System.out.println("Priority: Serious");
        } else {
            System.out.println("Priority: Normal");
        }

        System.out.println("----------------------");
    }
}

public class HospitalEmergencyManagement {

    static PriorityQueue<Patient> patients =
        new PriorityQueue<>(
            Comparator.comparingInt((Patient p) -> p.priority)
                      .thenComparingInt(p -> p.patientId)
        );

    static Scanner sc = new Scanner(System.in);

    static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Patient p : patients) {
            if (p.patientId == id) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.println("1. Critical");
        System.out.println("2. Serious");
        System.out.println("3. Normal");
        System.out.print("Enter Priority: ");

        int priority = sc.nextInt();

        if (priority < 1 || priority > 3) {
            System.out.println("Invalid Priority!");
            return;
        }

        patients.offer(new Patient(id, name, priority));

        System.out.println("Patient added successfully!");
    }

    static void displayNextPatient() {
        if (patients.isEmpty()) {
            System.out.println("No patients waiting!");
        } else {
            System.out.println("Next Patient to be Treated:");
            patients.peek().display();
        }
    }

    static void treatPatient() {
        if (patients.isEmpty()) {
            System.out.println("No patients available!");
            return;
        }

        Patient p = patients.poll();

        System.out.println("Patient Treated:");
        p.display();
    }

    static void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients available!");
            return;
        }

        PriorityQueue<Patient> temp = new PriorityQueue<>(patients);

        System.out.println("Patients in Treatment Priority Order:");

        while (!temp.isEmpty()) {
            temp.poll().display();
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== HOSPITAL EMERGENCY MANAGEMENT =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Next Patient");
            System.out.println("3. Treat Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addPatient(); break;
                case 2: displayNextPatient(); break;
                case 3: treatPatient(); break;
                case 4: displayAllPatients(); break;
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
