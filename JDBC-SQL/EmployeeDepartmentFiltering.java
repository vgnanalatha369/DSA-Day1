package JDBC-SQL;

import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentFiltering {
    static final String URL = "jdbc:mysql://localhost:3306/employee_filter_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.println("\nEmployees in " + department + " Department:");
            String q1 = "SELECT * FROM employees WHERE department = ?";
            try (PreparedStatement ps = con.prepareStatement(q1)) {
                ps.setString(1, department);
                displayEmployees(ps);
            }

            System.out.println("\nEmployees earning above 40000:");
            String q2 = "SELECT * FROM employees WHERE salary > ?";
            try (PreparedStatement ps = con.prepareStatement(q2)) {
                ps.setDouble(1, 40000);
                displayEmployees(ps);
            }

            System.out.println("\nEmployees earning between 30000 and 60000:");
            String q3 = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";
            try (PreparedStatement ps = con.prepareStatement(q3)) {
                ps.setDouble(1, 30000);
                ps.setDouble(2, 60000);
                displayEmployees(ps);
            }

            System.out.println("\nEmployees sorted by salary:");
            String q4 = "SELECT * FROM employees ORDER BY salary ASC";
            try (PreparedStatement ps = con.prepareStatement(q4)) {
                displayEmployees(ps);
            }

            System.out.println("\nTop 5 Highest-Paid Employees:");
            String q5 = "SELECT * FROM employees ORDER BY salary DESC LIMIT ?";
            try (PreparedStatement ps = con.prepareStatement(q5)) {
                ps.setInt(1, 5);
                displayEmployees(ps);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }

    static void displayEmployees(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.executeQuery()) {
            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
            }

            if (!found) {
                System.out.println("No employee records found.");
            }
        }
    }
}