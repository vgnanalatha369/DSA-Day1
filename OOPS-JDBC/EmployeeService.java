package OOPS-JDBC;

import java.util.ArrayList;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) {
        if (dao.insertEmployee(e)) {
            System.out.println("Employee inserted successfully.");
        } else {
            System.out.println("Employee insertion failed.");
        }
    }

    public void displayEmployees() {
        ArrayList<Employee> list = dao.getAllEmployees();

        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : list) {
            e.display();
        }
    }

    public void searchEmployee(int id) {
        Employee e = dao.searchEmployee(id);

        if (e != null) {
            e.display();
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateSalary(int id, double salary) {
        if (salary < 0) {
            System.out.println("Salary cannot be negative.");
        } else if (dao.updateSalary(id, salary)) {
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Employee not found or update failed.");
        }
    }

    public void deleteEmployee(int id) {
        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }
}