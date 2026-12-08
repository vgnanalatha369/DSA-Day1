package JDBC-SQL;

import java.sql.*;
import java.util.Scanner;

public class ProductInventoryAnalysis {
    static final String URL = "jdbc:mysql://localhost:3306/product_analysis_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Products with quantity below 10:");

            String q1 = "SELECT * FROM products WHERE quantity < ?";
            try (PreparedStatement ps = con.prepareStatement(q1)) {
                ps.setInt(1, 10);
                displayProducts(ps);
            }

            System.out.println("\nTotal Inventory Value:");

            String q2 = "SELECT SUM(price * quantity) AS total_value FROM products";
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q2)) {
                if (rs.next()) {
                    System.out.println("Total Value: " + rs.getDouble("total_value"));
                }
            }

            System.out.print("\nEnter Product Category: ");
            String category = sc.nextLine();

            System.out.println("\nProducts in " + category + " Category:");

            String q3 = "SELECT * FROM products WHERE category = ?";
            try (PreparedStatement ps = con.prepareStatement(q3)) {
                ps.setString(1, category);
                displayProducts(ps);
            }

            System.out.println("\nMost Expensive Product:");

            String q4 = "SELECT * FROM products ORDER BY price DESC LIMIT 1";
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q4)) {
                if (rs.next()) {
                    showProduct(rs);
                } else {
                    System.out.println("No products found.");
                }
            }

            System.out.println("\nProducts Sorted by Price:");

            String q5 = "SELECT * FROM products ORDER BY price ASC";
            try (PreparedStatement ps = con.prepareStatement(q5)) {
                displayProducts(ps);
            }

            System.out.print("\nEnter Product ID to Update Stock: ");
            int id = sc.nextInt();

            System.out.print("Enter New Stock Received: ");
            int stock = sc.nextInt();

            if (stock <= 0) {
                System.out.println("Stock received must be greater than zero.");
            } else {
                String q6 = "UPDATE products SET quantity = quantity + ? WHERE product_id = ?";

                try (PreparedStatement ps = con.prepareStatement(q6)) {
                    ps.setInt(1, stock);
                    ps.setInt(2, id);

                    int rows = ps.executeUpdate();

                    System.out.println(rows > 0
                            ? "Stock updated successfully."
                            : "Product ID not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }

    static void displayProducts(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.executeQuery()) {
            boolean found = false;

            while (rs.next()) {
                found = true;
                showProduct(rs);
            }

            if (!found) {
                System.out.println("No products found.");
            }
        }
    }

    static void showProduct(ResultSet rs) throws SQLException {
        System.out.println("\nProduct ID: " + rs.getInt("product_id"));
        System.out.println("Product Name: " + rs.getString("product_name"));
        System.out.println("Category: " + rs.getString("category"));
        System.out.println("Price: " + rs.getDouble("price"));
        System.out.println("Quantity: " + rs.getInt("quantity"));
    }
}