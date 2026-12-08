import java.util.Scanner;

public class TrainingInstituteMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrainingInstituteService service = new TrainingInstituteService();
        int choice = -1;

        do {
            System.out.println("\\n===== TRAINING INSTITUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Search Student By ID");
            System.out.println("7. Update Student");
            System.out.println("8. Delete Student");
            System.out.println("9. Display Enrollments and Pending Fees");
            System.out.println("10. Display Total Course Collections");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter department: ");
                        String department = sc.nextLine();
                        service.addStudent(new Student(name, email, phone, department));
                        break;

                    case 2:
                        System.out.print("Enter course name: ");
                        String courseName = sc.nextLine();
                        System.out.print("Enter course fee: ");
                        double fee = Double.parseDouble(sc.nextLine());
                        System.out.print("Enter duration in months: ");
                        int duration = Integer.parseInt(sc.nextLine());
                        service.addCourse(new Course(0, courseName, fee, duration));
                        break;

                    case 3:
                        System.out.print("Enter student ID: ");
                        int studentId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter course ID: ");
                        int courseId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter amount paid: ");
                        double paid = Double.parseDouble(sc.nextLine());
                        service.enrollStudent(new Enrollment(studentId, courseId, paid, "Pending"));
                        break;

                    case 4:
                        service.displayStudents();
                        break;

                    case 5:
                        service.displayCourses();
                        break;

                    case 6:
                        System.out.print("Enter student ID: ");
                        service.searchStudent(Integer.parseInt(sc.nextLine()));
                        break;

                    case 7:
                        System.out.print("Enter student ID: ");
                        int updateId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();
                        System.out.print("Enter new email: ");
                        String newEmail = sc.nextLine();
                        System.out.print("Enter new phone: ");
                        String newPhone = sc.nextLine();
                        System.out.print("Enter new department: ");
                        String newDepartment = sc.nextLine();
                        service.updateStudent(new Student(updateId, newName,
                                newEmail, newPhone, newDepartment));
                        break;

                    case 8:
                        System.out.print("Enter student ID: ");
                        service.deleteStudent(Integer.parseInt(sc.nextLine()));
                        break;

                    case 9:
                        service.displayEnrollments();
                        break;

                    case 10:
                        service.displayCourseCollections();
                        break;

                    case 0:
                        System.out.println("Exiting application...");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);

        sc.close();
    }
}
