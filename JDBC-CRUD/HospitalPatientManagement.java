package JDBC-CRUD;

import java.sql.*;
import java.util.Scanner;

public class HospitalPatientManagement {
    static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            int choice;

            do {
                System.out.println("\n--- HOSPITAL PATIENT MANAGEMENT ---");
                System.out.println("1. Register Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Update Doctor and Consultation Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Patients by Doctor");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Patient Name: ");
                        String name = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Disease: ");
                        String disease = sc.nextLine();
                        System.out.print("Doctor Name: ");
                        String doctor = sc.nextLine();
                        System.out.print("Consultation Fee: ");
                        double fee = sc.nextDouble();

                        String insert = "INSERT INTO patients (patient_name, age, disease, doctor_name, consultation_fee) VALUES (?, ?, ?, ?, ?)";
                        try (PreparedStatement ps = con.prepareStatement(insert)) {
                            ps.setString(1, name);
                            ps.setInt(2, age);
                            ps.setString(3, disease);
                            ps.setString(4, doctor);
                            ps.setDouble(5, fee);
                            System.out.println(ps.executeUpdate() > 0 ? "Patient registered successfully." : "Registration failed.");
                        }
                        break;

                    case 2:
                        displayPatients(con, "SELECT * FROM patients", null);
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE patient_id = ?")) {
                            ps.setInt(1, id);
                            try (ResultSet rs = ps.executeQuery()) {
                                if (rs.next()) {
                                    showPatient(rs);
                                } else {
                                    System.out.println("Patient not found.");
                                }
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Enter Patient ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Doctor Name: ");
                        String newDoctor = sc.nextLine();
                        System.out.print("Enter New Consultation Fee: ");
                        double newFee = sc.nextDouble();

                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE patients SET doctor_name = ?, consultation_fee = ? WHERE patient_id = ?")) {
                            ps.setString(1, newDoctor);
                            ps.setDouble(2, newFee);
                            ps.setInt(3, updateId);
                            System.out.println(ps.executeUpdate() > 0 ? "Patient details updated." : "Patient ID not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Patient ID to delete: ");
                        int deleteId = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement("DELETE FROM patients WHERE patient_id = ?")) {
                            ps.setInt(1, deleteId);
                            System.out.println(ps.executeUpdate() > 0 ? "Patient deleted successfully." : "Patient ID not found.");
                        }
                        break;

                    case 6:
                        System.out.print("Enter Doctor Name: ");
                        String searchDoctor = sc.nextLine();
                        displayPatients(con, "SELECT * FROM patients WHERE doctor_name = ?", searchDoctor);
                        break;

                    case 0:
                        System.out.println("Exiting Hospital Management.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void displayPatients(Connection con, String sql, String doctor) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            if (doctor != null) {
                ps.setString(1, doctor);
            }

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    showPatient(rs);
                }

                if (!found) {
                    System.out.println("No patient records found.");
                }
            }
        }
    }

    static void showPatient(ResultSet rs) throws SQLException {
        System.out.println("\nPatient ID: " + rs.getInt("patient_id"));
        System.out.println("Name: " + rs.getString("patient_name"));
        System.out.println("Age: " + rs.getInt("age"));
        System.out.println("Disease: " + rs.getString("disease"));
        System.out.println("Doctor: " + rs.getString("doctor_name"));
        System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
    }
}