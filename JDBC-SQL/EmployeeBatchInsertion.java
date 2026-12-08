package JDBC-SQL;

import java.sql.*;
import java.util.Scanner;

public class EmployeeBatchInsertion {
    static final String URL = "jdbc:mysql://localhost:3306/employee_batch_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sql = "INSERT INTO employees (employee_name, designation, department, salary) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("Enter details of 10 Employees:");

            for (int i = 1; i <= 10; i++) {
                System.out.println("\nEmployee " + i);

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, designation);
                ps.setString(3, department);
                ps.setDouble(4, salary);

                ps.addBatch();
            }

            try {
                int[] results = ps.executeBatch();
                int successful = 0;

                for (int result : results) {
                    if (result == 1 || result == Statement.SUCCESS_NO_INFO) {
                        successful++;
                    }
                }

                System.out.println("\nBatch Insertion Completed.");
                System.out.println("Successfully Processed Records: " + successful);

            } catch (BatchUpdateException e) {
                int successful = 0;

                for (int result : e.getUpdateCounts()) {
                    if (result != Statement.EXECUTE_FAILED) {
                        successful++;
                    }
                }

                System.out.println("Batch insertion encountered an error.");
                System.out.println("Successfully Processed Records: " + successful);
                System.out.println("Error: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}