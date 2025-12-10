package ua.example.dao;

import ua.example.db.DBConnection;
import ua.example.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    private final DBConnection db;

    public EmployeeDAO(DBConnection db) { this.db = db; }

    public List<Employee> findAll() throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, department_id FROM employee";
        try (Connection c = db.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            List<Employee> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("last_name"),
                        rs.getString("first_name"),
                        rs.getString("position"),
                        (Integer) rs.getObject("department_id")
                ));
            }
            return list;
        }
    }



    public List<Employee> findByDepartment(int departmentId) throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, department_id FROM employee WHERE department_id = ?";
        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, departmentId);
            ResultSet rs = ps.executeQuery();
            List<Employee> list = new ArrayList<>();

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("last_name"),
                        rs.getString("first_name"),
                        rs.getString("position"),
                        (Integer) rs.getObject("department_id")
                ));
            }
            return list;
        }
    }


    public int addEmployee(String lastName, String firstName, String position, Integer departmentId) throws SQLException {
        String sql = "INSERT INTO employee (last_name, first_name, position, department_id) VALUES (?, ?, ?, ?)";
        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, lastName);
            ps.setString(2, firstName);
            ps.setString(3, position);

            if (departmentId == null) ps.setNull(4, Types.INTEGER);
            else ps.setInt(4, departmentId);

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
            return -1;
        }
    }


    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        }
    }

    public Employee findById(int id) throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, department_id FROM employee WHERE id = ?";
        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Employee(
                            rs.getInt("id"),
                            rs.getString("last_name"),
                            rs.getString("first_name"),
                            rs.getString("position"),
                            (Integer) rs.getObject("department_id")
                    );
                }
                return null;
            }
        }
    }

}
