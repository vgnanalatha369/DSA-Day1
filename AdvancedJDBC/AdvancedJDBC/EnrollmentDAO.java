import java.sql.*;

public class EnrollmentDAO {
    public boolean enrollStudent(Enrollment enrollment) {
        String sql = "INSERT INTO enrollments(student_id,course_id,amount_paid,enrollment_status) VALUES(?,?,?,?)";
        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            double fee;
            String courseCheck = "SELECT course_fee FROM courses WHERE course_id=?";
            try (PreparedStatement ps = con.prepareStatement(courseCheck)) {
                ps.setInt(1, enrollment.getCourseId());
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Course not found");
                    }
                    fee = rs.getDouble("course_fee");
                }
            }

            String studentCheck = "SELECT student_id FROM students WHERE student_id=?";
            try (PreparedStatement ps = con.prepareStatement(studentCheck)) {
                ps.setInt(1, enrollment.getStudentId());
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Student not found");
                    }
                }
            }

            if (enrollment.getAmountPaid() < 0 || enrollment.getAmountPaid() > fee) {
                throw new SQLException("Payment must be between 0 and the course fee");
            }

            String status = enrollment.getAmountPaid() == fee ? "Completed" : "Pending";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, enrollment.getStudentId());
                ps.setInt(2, enrollment.getCourseId());
                ps.setDouble(3, enrollment.getAmountPaid());
                ps.setString(4, status);
                ps.executeUpdate();
            }

            con.commit();
            return true;
        } catch (Exception e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    System.out.println("Rollback error: " + rollbackError.getMessage());
                }
            }
            System.out.println("Enrollment failed: " + e.getMessage());
            return false;
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    System.out.println("Connection closing error: " + e.getMessage());
                }
            }
        }
    }

    public void displayEnrollments() {
        String sql = "SELECT s.student_name, c.course_name, e.amount_paid, c.course_fee, e.enrollment_status "
                + "FROM enrollments e JOIN students s ON e.student_id=s.student_id "
                + "JOIN courses c ON e.course_id=c.course_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\\nStudent | Course | Paid | Pending | Status");
            while (rs.next()) {
                double pending = rs.getDouble("course_fee") - rs.getDouble("amount_paid");
                System.out.println(rs.getString("student_name") + " | "
                        + rs.getString("course_name") + " | "
                        + rs.getDouble("amount_paid") + " | "
                        + pending + " | " + rs.getString("enrollment_status"));
            }
        } catch (SQLException e) {
            System.out.println("Enrollment display error: " + e.getMessage());
        }
    }

    public void displayCourseCollections() {
        String sql = "SELECT c.course_name, COALESCE(SUM(e.amount_paid),0) AS total_collected "
                + "FROM courses c LEFT JOIN enrollments e ON c.course_id=e.course_id "
                + "GROUP BY c.course_id,c.course_name";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\\nCourse | Total Amount Collected");
            while (rs.next()) {
                System.out.println(rs.getString("course_name") + " | "
                        + rs.getDouble("total_collected"));
            }
        } catch (SQLException e) {
            System.out.println("Collection report error: " + e.getMessage());
        }
    }
}
