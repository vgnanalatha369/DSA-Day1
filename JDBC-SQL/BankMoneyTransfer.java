package JDBC-SQL;

import java.sql.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class BankMoneyTransfer {
    static final String URL = "jdbc:mysql://localhost:3306/bank_transfer_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Sender Account Number: ");
            String sender = sc.nextLine();

            System.out.print("Enter Receiver Account Number: ");
            String receiver = sc.nextLine();

            System.out.print("Enter Transfer Amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Transfer amount must be greater than zero.");
                return;
            }

            if (sender.equals(receiver)) {
                System.out.println("Sender and receiver accounts must be different.");
                return;
            }

            con.setAutoCommit(false);

            try {
                BigDecimal senderBalance = null;
                boolean senderExists = false;
                boolean receiverExists = false;

                String selectSql = "SELECT balance FROM accounts WHERE account_number = ? FOR UPDATE";

                try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                    ps.setString(1, sender);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            senderExists = true;
                            senderBalance = rs.getBigDecimal("balance");
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                    ps.setString(1, receiver);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            receiverExists = true;
                        }
                    }
                }

                if (!senderExists || !receiverExists) {
                    con.rollback();
                    System.out.println("Sender or receiver account does not exist.");
                    return;
                }

                if (senderBalance.compareTo(amount) < 0) {
                    con.rollback();
                    System.out.println("Insufficient balance. Transaction cancelled.");
                    return;
                }

                String debitSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";

                try (PreparedStatement ps = con.prepareStatement(debitSql)) {
                    ps.setBigDecimal(1, amount);
                    ps.setString(2, sender);

                    int rows = ps.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException("Sender account update failed.");
                    }
                }

                String creditSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                try (PreparedStatement ps = con.prepareStatement(creditSql)) {
                    ps.setBigDecimal(1, amount);
                    ps.setString(2, receiver);

                    int rows = ps.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException("Receiver account update failed.");
                    }
                }

                con.commit();

                System.out.println("\nMoney Transferred Successfully!");
                System.out.println("Sender Account: " + sender);
                System.out.println("Receiver Account: " + receiver);
                System.out.println("Transfer Amount: " + amount);

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction Failed. Changes rolled back.");
                System.out.println("Error: " + e.getMessage());

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}