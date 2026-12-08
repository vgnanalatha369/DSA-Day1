package JDBC-CRUD;

import java.sql.*;
import java.util.Scanner;

public class BankingTransactionManagement {
    static final String URL = "jdbc:mysql://localhost:3306/bank_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            int choice;

            do {
                System.out.println("\n--- BANKING TRANSACTION MANAGEMENT ---");
                System.out.println("1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account by Number");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Account Holder Name: ");
                        String holder = sc.nextLine();
                        System.out.print("Account Number: ");
                        String number = sc.nextLine();
                        System.out.print("Opening Balance: ");
                        double balance = sc.nextDouble();

                        if (balance < 0) {
                            System.out.println("Balance cannot be negative.");
                            break;
                        }

                        String insert = "INSERT INTO accounts (account_holder, account_number, balance) VALUES (?, ?, ?)";
                        try (PreparedStatement ps = con.prepareStatement(insert)) {
                            ps.setString(1, holder);
                            ps.setString(2, number);
                            ps.setBigDecimal(3, java.math.BigDecimal.valueOf(balance));
                            System.out.println(ps.executeUpdate() > 0 ? "Account created successfully." : "Account creation failed.");
                        }
                        break;

                    case 2:
                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery("SELECT * FROM accounts")) {
                            boolean found = false;

                            while (rs.next()) {
                                found = true;
                                showAccount(rs);
                            }

                            if (!found) {
                                System.out.println("No accounts found.");
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        String searchNumber = sc.nextLine();

                        try (PreparedStatement ps = con.prepareStatement(
                                "SELECT * FROM accounts WHERE account_number = ?")) {
                            ps.setString(1, searchNumber);

                            try (ResultSet rs = ps.executeQuery()) {
                                if (rs.next()) {
                                    showAccount(rs);
                                } else {
                                    System.out.println("Account not found.");
                                }
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        String depositNumber = sc.nextLine();
                        System.out.print("Enter Deposit Amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            System.out.println("Deposit amount must be greater than zero.");
                            break;
                        }

                        String depositSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
                        try (PreparedStatement ps = con.prepareStatement(depositSql)) {
                            ps.setBigDecimal(1, java.math.BigDecimal.valueOf(deposit));
                            ps.setString(2, depositNumber);

                            System.out.println(ps.executeUpdate() > 0
                                    ? "Money deposited successfully."
                                    : "Account not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        String withdrawNumber = sc.nextLine();
                        System.out.print("Enter Withdrawal Amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= 0) {
                            System.out.println("Withdrawal amount must be greater than zero.");
                            break;
                        }

                        String withdrawSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?";
                        try (PreparedStatement ps = con.prepareStatement(withdrawSql)) {
                            ps.setBigDecimal(1, java.math.BigDecimal.valueOf(withdraw));
                            ps.setString(2, withdrawNumber);
                            ps.setBigDecimal(3, java.math.BigDecimal.valueOf(withdraw));

                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Money withdrawn successfully.");
                            } else {
                                System.out.println("Account not found or insufficient balance.");
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Exiting Banking System.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void showAccount(ResultSet rs) throws SQLException {
        System.out.println("\nAccount ID: " + rs.getInt("account_id"));
        System.out.println("Account Holder: " + rs.getString("account_holder"));
        System.out.println("Account Number: " + rs.getString("account_number"));
        System.out.println("Balance: " + rs.getBigDecimal("balance"));
    }
}