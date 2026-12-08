package JDBC-CRUD;

import java.sql.*;
import java.util.Scanner;

public class OnlineCourseEnrollment {
    static final String URL = "jdbc:mysql://localhost:3306/course_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            int choice;

            do {
                System.out.println("\n--- ONLINE COURSE ENROLLMENT ---");
                System.out.println("1. Insert Enrollment");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search Enrollment by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Pending Fees");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Course Name: ");
                        String course = sc.nextLine();
                        System.out.print("Course Fee: ");
                        double fee = sc.nextDouble();
                        System.out.print("Amount Paid: ");
                        double paid = sc.nextDouble();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid fee or amount paid.");
                            break;
                        }

                        String status = paid >= fee ? "Paid" : "Pending";

                        String insert = "INSERT INTO enrollments (student_name, email, course_name, course_fee, amount_paid, status) VALUES (?, ?, ?, ?, ?, ?)";
                        try (PreparedStatement ps = con.prepareStatement(insert)) {
                            ps.setString(1, name);
                            ps.setString(2, email);
                            ps.setString(3, course);
                            ps.setDouble(4, fee);
                            ps.setDouble(5, paid);
                            ps.setString(6, status);

                            System.out.println(ps.executeUpdate() > 0
                                    ? "Enrollment inserted successfully."
                                    : "Enrollment failed.");
                        }
                        break;

                    case 2:
                        displayEnrollments(con, "SELECT * FROM enrollments", null);
                        break;

                    case 3:
                        System.out.print("Enter Student Email: ");
                        String searchEmail = sc.nextLine();
                        displayEnrollments(con, "SELECT * FROM enrollments WHERE email = ?", searchEmail);
                        break;

                    case 4:
                        System.out.print("Enter Enrollment ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter New Amount Paid: ");
                        double newPaid = sc.nextDouble();

                        String update = "UPDATE enrollments SET amount_paid = ?, status = CASE WHEN ? >= course_fee THEN 'Paid' ELSE 'Pending' END WHERE enrollment_id = ? AND ? >= 0 AND ? <= course_fee";

                        try (PreparedStatement ps = con.prepareStatement(update)) {
                            ps.setDouble(1, newPaid);
                            ps.setDouble(2, newPaid);
                            ps.setInt(3, id);
                            ps.setDouble(4, newPaid);
                            ps.setDouble(5, newPaid);

                            int rows = ps.executeUpdate();

                            System.out.println(rows > 0
                                    ? "Amount paid updated successfully."
                                    : "Invalid amount or enrollment ID not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Enrollment ID to delete: ");
                        int deleteId = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement(
                                "DELETE FROM enrollments WHERE enrollment_id = ?")) {
                            ps.setInt(1, deleteId);
                            System.out.println(ps.executeUpdate() > 0
                                    ? "Enrollment deleted successfully."
                                    : "Enrollment not found.");
                        }
                        break;

                    case 6:
                        displayEnrollments(con,
                                "SELECT * FROM enrollments WHERE amount_paid < course_fee", null);
                        break;

                    case 0:
                        System.out.println("Exiting Enrollment System.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void displayEnrollments(Connection con, String sql, String email) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            if (email != null) {
                ps.setString(1, email);
            }

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    showEnrollment(rs);
                }

                if (!found) {
                    System.out.println("No enrollment records found.");
                }
            }
        }
    }

    static void showEnrollment(ResultSet rs) throws SQLException {
        System.out.println("\nEnrollment ID: " + rs.getInt("enrollment_id"));
        System.out.println("Student Name: " + rs.getString("student_name"));
        System.out.println("Email: " + rs.getString("email"));
        System.out.println("Course Name: " + rs.getString("course_name"));
        System.out.println("Course Fee: " + rs.getDouble("course_fee"));
        System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
        System.out.println("Status: " + rs.getString("status"));
    }
}