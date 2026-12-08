package JDBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteProductRecord {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "your_password";

        String deleteSql = "DELETE FROM products WHERE product_id = ?";
        String selectSql = "SELECT * FROM products";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(deleteSql);

            System.out.print("Enter Product ID to delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product ID not found.");
            }

            System.out.println("Affected Rows: " + rows);

            PreparedStatement displayPs = con.prepareStatement(selectSql);

            ResultSet rs = displayPs.executeQuery();

            System.out.println("\nREMAINING PRODUCT DETAILS");
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-10s %-20s %-15s %-10s %-10s%n",
                    "ID", "Name", "Category", "Price", "Quantity");
            System.out.println("---------------------------------------------------------------");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.printf("%-10d %-20s %-15s %-10.2f %-10d%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"));
            }

            if (!found) {
                System.out.println("No products available.");
            }

            rs.close();
            displayPs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}