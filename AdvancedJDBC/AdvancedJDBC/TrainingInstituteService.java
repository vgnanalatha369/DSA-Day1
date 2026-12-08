import java.util.ArrayList;
import java.util.HashMap;

public class TrainingInstituteService {
    private final StudentDAO studentDAO = new StudentDAO();
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Course> courses = new HashMap<>();

    public void addStudent(Student student) {
        System.out.println(studentDAO.addStudent(student)
                ? "Student added successfully" : "Student addition failed");
    }

    public void displayStudents() {
        students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void searchStudent(int id) {
        Student student = studentDAO.getStudentById(id);
        System.out.println(student != null ? student : "Student not found");
    }

    public void updateStudent(Student student) {
        System.out.println(studentDAO.updateStudent(student)
                ? "Student updated successfully" : "Student update failed");
    }

    public void deleteStudent(int id) {
        System.out.println(studentDAO.deleteStudent(id)
                ? "Student deleted successfully"
                : "Student deletion failed. Check whether enrollments reference this student.");
    }

    public void addCourse(Course course) {
        System.out.println(courseDAO.addCourse(course)
                ? "Course added successfully" : "Course addition failed");
    }

    public void displayCourses() {
        courses = courseDAO.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found");
            return;
        }
        for (Course course : courses.values()) {
            System.out.println(course);
        }
    }

    public void enrollStudent(Enrollment enrollment) {
        if (enrollmentDAO.enrollStudent(enrollment)) {
            System.out.println("Enrollment successful");
        }
    }

    public void displayEnrollments() {
        enrollmentDAO.displayEnrollments();
    }

    public void displayCourseCollections() {
        enrollmentDAO.displayCourseCollections();
    }
}
