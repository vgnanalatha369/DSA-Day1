
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Employee {
    private String name;
    private double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void display(int id) {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs. " + salary);
        System.out.println("-------------------------");
    }
}

public class EmployeeSalaryManagement {

    static HashMap<Integer, Employee> employees = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (employees.containsKey(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        if (salary < 0) {
            System.out.println("Salary cannot be negative!");
            return;
        }

        employees.put(id, new Employee(name, salary));

        System.out.println("Employee added successfully!");
    }

    static void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee emp = employees.get(id);

        if (emp != null) {
            System.out.println("Employee Found:");
            emp.display(id);
        } else {
            System.out.println("Employee not found!");
        }
    }

    static void updateSalary() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee emp = employees.get(id);

        if (emp != null) {
            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            if (salary < 0) {
                System.out.println("Salary cannot be negative!");
                return;
            }

            emp.setSalary(salary);
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    static void removeEmployee() {
        System.out.print("Enter Employee ID to Remove: ");
        int id = sc.nextInt();

        if (employees.remove(id) != null) {
            System.out.println("Employee removed successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    static void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records available!");
            return;
        }

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            entry.getValue().display(entry.getKey());
        }
    }

    static void displayAbove50000() {
        boolean found = false;

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            if (entry.getValue().getSalary() > 50000) {
                entry.getValue().display(entry.getKey());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees earning above Rs. 50,000.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== EMPLOYEE SALARY MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Display Employees Earning Above 50000");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: searchEmployee(); break;
                case 3: updateSalary(); break;
                case 4: removeEmployee(); break;
                case 5: displayAllEmployees(); break;
                case 6: displayAbove50000(); break;
                case 7:
                    System.out.println("Application Closed!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
