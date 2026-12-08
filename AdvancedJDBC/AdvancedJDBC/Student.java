public class Student {
    private int studentId;
    private String studentName;
    private String email;
    private String phone;
    private String department;

    public Student(int studentId, String studentName, String email,
                   String phone, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.phone = phone;
        this.department = department;
    }

    public Student(String studentName, String email,
                   String phone, String department) {
        this(0, studentName, email, phone, department);
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDepartment() { return department; }

    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return studentId + " | " + studentName + " | " + email
                + " | " + phone + " | " + department;
    }
}
