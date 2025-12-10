package ua.example.dao;

import ua.example.db.DBConnection;
import ua.example.model.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    private final DBConnection db;

    public TaskDAO(DBConnection db) {
        this.db = db;
    }

    // === 1. Отримати всі завдання ===
    public List<Task> findAll() throws SQLException {
        String sql = "SELECT id, description, employee_id FROM task";
        try (Connection c = db.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            List<Task> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Task(
                        rs.getInt("id"),
                        rs.getString("description"),
                        (Integer) rs.getObject("employee_id")
                ));
            }
            return list;
        }
    }

    // === 2. Додати завдання ===
    public int addTask(String description, Integer employeeId) throws SQLException {
        String sql = "INSERT INTO task (description, employee_id) VALUES (?, ?)";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, description);

            if (employeeId != null)
                ps.setInt(2, employeeId);
            else
                ps.setNull(2, Types.INTEGER);

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
            return -1;
        }
    }

    // === 3. Завдання конкретного співробітника ===
    public List<Task> findByEmployee(int employeeId) throws SQLException {
        String sql = "SELECT id, description, employee_id FROM task WHERE employee_id = ?";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {
                List<Task> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(new Task(
                            rs.getInt("id"),
                            rs.getString("description"),
                            (Integer) rs.getObject("employee_id")
                    ));
                }
                return list;
            }
        }
    }

    // === 4. Видалити завдання ===
    public boolean deleteTask(int id) throws SQLException {
        String sql = "DELETE FROM task WHERE id = ?";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
