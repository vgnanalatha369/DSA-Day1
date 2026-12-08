package JDBC-CRUD;

import java.sql.*;
import java.util.Scanner;

public class LibraryBookManagement {
    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            int choice;

            do {
                System.out.println("\n--- LIBRARY BOOK MANAGEMENT ---");
                System.out.println("1. Insert Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Update Book Price and Copies");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Book Name: ");
                        String name = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Available Copies: ");
                        int copies = sc.nextInt();

                        String insert = "INSERT INTO books (book_name, author, price, available_copies) VALUES (?, ?, ?, ?)";
                        try (PreparedStatement ps = con.prepareStatement(insert)) {
                            ps.setString(1, name);
                            ps.setString(2, author);
                            ps.setDouble(3, price);
                            ps.setInt(4, copies);
                            System.out.println(ps.executeUpdate() > 0 ? "Book inserted successfully." : "Insertion failed.");
                        }
                        break;

                    case 2:
                        displayBooks(con, "SELECT * FROM books");
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE book_id = ?")) {
                            ps.setInt(1, searchId);
                            try (ResultSet rs = ps.executeQuery()) {
                                if (rs.next()) {
                                    showBook(rs);
                                } else {
                                    System.out.println("Book not found.");
                                }
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        int updateId = sc.nextInt();
                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();
                        System.out.print("Enter New Available Copies: ");
                        int newCopies = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE books SET price = ?, available_copies = ? WHERE book_id = ?")) {
                            ps.setDouble(1, newPrice);
                            ps.setInt(2, newCopies);
                            ps.setInt(3, updateId);
                            System.out.println(ps.executeUpdate() > 0 ? "Book updated successfully." : "Book ID not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Book ID to delete: ");
                        int deleteId = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE book_id = ?")) {
                            ps.setInt(1, deleteId);
                            System.out.println(ps.executeUpdate() > 0 ? "Book deleted successfully." : "Book ID not found.");
                        }
                        break;

                    case 6:
                        displayBooks(con, "SELECT * FROM books WHERE available_copies > 0");
                        break;

                    case 0:
                        System.out.println("Exiting Library Management.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void displayBooks(Connection con, String sql) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            boolean found = false;

            while (rs.next()) {
                found = true;
                showBook(rs);
            }

            if (!found) {
                System.out.println("No books found.");
            }
        }
    }

    static void showBook(ResultSet rs) throws SQLException {
        System.out.println("\nBook ID: " + rs.getInt("book_id"));
        System.out.println("Book Name: " + rs.getString("book_name"));
        System.out.println("Author: " + rs.getString("author"));
        System.out.println("Price: " + rs.getDouble("price"));
        System.out.println("Available Copies: " + rs.getInt("available_copies"));
    }
}