package JDBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DisplayAllEmployees {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "your_password";

        String sql = "SELECT * FROM employees";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nEMPLOYEE DETAILS");
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-10s %-20s %-15s %-15s %-10s%n",
                    "ID", "Name", "Designation", "Department", "Salary");
            System.out.println("---------------------------------------------------------------");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.printf("%-10d %-20s %-15s %-15s %-10.2f%n",
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary"));
            }

            if (!found) {
                System.out.println("No employee records found.");
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}