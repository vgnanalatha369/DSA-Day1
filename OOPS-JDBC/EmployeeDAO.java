package OOPS-JDBC;

import java.sql.*;
import java.util.ArrayList;

public class EmployeeDAO {

    public boolean insertEmployee(Employee e) {
        String sql = "INSERT INTO employees (employee_name, designation, department, salary) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEmployeeName());
            ps.setString(2, e.getDesignation());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Insert Error: " + ex.getMessage());
            return false;
        }
    }

    public ArrayList<Employee> getAllEmployees() {
        ArrayList<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Employee e = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );

                list.add(e);
            }

        } catch (SQLException ex) {
            System.out.println("Display Error: " + ex.getMessage());
        }

        return list;
    }

    public Employee searchEmployee(int id) {
        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getInt("employee_id"),
                            rs.getString("employee_name"),
                            rs.getString("designation"),
                            rs.getString("department"),
                            rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException ex) {
            System.out.println("Search Error: " + ex.getMessage());
        }

        return null;
    }

    public boolean updateSalary(int id, double salary) {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Update Error: " + ex.getMessage());
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Delete Error: " + ex.getMessage());
            return false;
        }
    }
}