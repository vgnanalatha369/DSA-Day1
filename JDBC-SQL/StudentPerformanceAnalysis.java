package JDBC-SQL;

import java.sql.*;

public class StudentPerformanceAnalysis {
    static final String URL = "jdbc:mysql://localhost:3306/student_performance_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            String q1 = "SELECT COUNT(*) AS total FROM students";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q1)) {
                if (rs.next()) {
                    System.out.println("Total Students: " + rs.getInt("total"));
                }
            }

            String q2 = "SELECT AVG(marks) AS average FROM students";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q2)) {
                if (rs.next()) {
                    System.out.println("Average Marks: " + rs.getDouble("average"));
                }
            }

            String q3 = "SELECT MAX(marks) AS highest, MIN(marks) AS lowest FROM students";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q3)) {
                if (rs.next()) {
                    System.out.println("Highest Marks: " + rs.getDouble("highest"));
                    System.out.println("Lowest Marks: " + rs.getDouble("lowest"));
                }
            }

            System.out.println("\nStudents Scoring Above Average:");

            String q4 = "SELECT * FROM students WHERE marks > (SELECT AVG(marks) FROM students)";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q4)) {
                displayStudents(rs);
            }

            System.out.println("\nDepartment-wise Student Count:");

            String q5 = "SELECT department, COUNT(*) AS total FROM students GROUP BY department";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q5)) {
                while (rs.next()) {
                    System.out.println(
                            rs.getString("department") + " : " +
                            rs.getInt("total") + " students");
                }
            }

            System.out.println("\nDepartment-wise Average Marks:");

            String q6 = "SELECT department, AVG(marks) AS average FROM students GROUP BY department";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(q6)) {
                while (rs.next()) {
                    System.out.println(
                            rs.getString("department") + " : " +
                            rs.getDouble("average"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void displayStudents(ResultSet rs) throws SQLException {
        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println("\nStudent ID: " + rs.getInt("student_id"));
            System.out.println("Name: " + rs.getString("student_name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Marks: " + rs.getDouble("marks"));
        }

        if (!found) {
            System.out.println("No students found.");
        }
    }
}