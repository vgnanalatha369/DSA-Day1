package JDBC-CRUD;

import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {
    static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            int choice;

            do {
                System.out.println("\n--- VEHICLE SERVICE MANAGEMENT ---");
                System.out.println("1. Register Service");
                System.out.println("2. Display All Services");
                System.out.println("3. Search by Vehicle Number");
                System.out.println("4. Update Service Status");
                System.out.println("5. Update Service Charges");
                System.out.println("6. Delete Completed Services");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Customer Name: ");
                        String customer = sc.nextLine();
                        System.out.print("Vehicle Number: ");
                        String vehicleNumber = sc.nextLine();
                        System.out.print("Vehicle Model: ");
                        String model = sc.nextLine();
                        System.out.print("Service Type: ");
                        String type = sc.nextLine();
                        System.out.print("Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();

                        if (charge < 0) {
                            System.out.println("Service charge cannot be negative.");
                            break;
                        }

                        System.out.print("Service Status: ");
                        String status = sc.nextLine();

                        String insert = "INSERT INTO vehicle_services (customer_name, vehicle_number, vehicle_model, service_type, service_charge, service_status) VALUES (?, ?, ?, ?, ?, ?)";

                        try (PreparedStatement ps = con.prepareStatement(insert)) {
                            ps.setString(1, customer);
                            ps.setString(2, vehicleNumber);
                            ps.setString(3, model);
                            ps.setString(4, type);
                            ps.setDouble(5, charge);
                            ps.setString(6, status);

                            System.out.println(ps.executeUpdate() > 0
                                    ? "Vehicle service registered successfully."
                                    : "Service registration failed.");
                        }
                        break;

                    case 2:
                        displayServices(con, "SELECT * FROM vehicle_services", null);
                        break;

                    case 3:
                        System.out.print("Enter Vehicle Number: ");
                        String searchNumber = sc.nextLine();

                        displayServices(con,
                                "SELECT * FROM vehicle_services WHERE vehicle_number = ?",
                                searchNumber);
                        break;

                    case 4:
                        System.out.print("Enter Service ID: ");
                        int statusId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Service Status: ");
                        String newStatus = sc.nextLine();

                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE vehicle_services SET service_status = ? WHERE service_id = ?")) {
                            ps.setString(1, newStatus);
                            ps.setInt(2, statusId);

                            System.out.println(ps.executeUpdate() > 0
                                    ? "Service status updated successfully."
                                    : "Service ID not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Service ID: ");
                        int chargeId = sc.nextInt();

                        System.out.print("Enter New Service Charge: ");
                        double newCharge = sc.nextDouble();

                        if (newCharge < 0) {
                            System.out.println("Service charge cannot be negative.");
                            break;
                        }

                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE vehicle_services SET service_charge = ? WHERE service_id = ?")) {
                            ps.setDouble(1, newCharge);
                            ps.setInt(2, chargeId);

                            System.out.println(ps.executeUpdate() > 0
                                    ? "Service charge updated successfully."
                                    : "Service ID not found.");
                        }
                        break;

                    case 6:
                        String deleteSql = "DELETE FROM vehicle_services WHERE LOWER(service_status) = 'completed'";

                        try (PreparedStatement ps = con.prepareStatement(deleteSql)) {
                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println(rows + " completed service record(s) deleted.");
                            } else {
                                System.out.println("No completed service records found.");
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Exiting Vehicle Service Management.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void displayServices(Connection con, String sql, String vehicleNumber)
            throws SQLException {

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            if (vehicleNumber != null) {
                ps.setString(1, vehicleNumber);
            }

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    showService(rs);
                }

                if (!found) {
                    System.out.println("No vehicle service records found.");
                }
            }
        }
    }

    static void showService(ResultSet rs) throws SQLException {
        System.out.println("\nService ID: " + rs.getInt("service_id"));
        System.out.println("Customer Name: " + rs.getString("customer_name"));
        System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
        System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
        System.out.println("Service Type: " + rs.getString("service_type"));
        System.out.println("Service Charge: " + rs.getDouble("service_charge"));
        System.out.println("Service Status: " + rs.getString("service_status"));
    }
}