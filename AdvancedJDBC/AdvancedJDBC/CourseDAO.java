import java.sql.*;
import java.util.HashMap;

public class CourseDAO {
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO courses(course_name,course_fee,duration) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, course.getCourseName());
            ps.setDouble(2, course.getCourseFee());
            ps.setInt(3, course.getDuration());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Course insertion error: " + e.getMessage());
            return false;
        }
    }

    public HashMap<Integer, Course> getAllCourses() {
        HashMap<Integer, Course> courses = new HashMap<>();
        String sql = "SELECT * FROM courses";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Course course = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getDouble("course_fee"),
                        rs.getInt("duration"));
                courses.put(course.getCourseId(), course);
            }
        } catch (SQLException e) {
            System.out.println("Course retrieval error: " + e.getMessage());
        }
        return courses;
    }
}
