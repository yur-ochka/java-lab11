package ua.example.dao;

import ua.example.model.Department;
import ua.example.db.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    private final DBConnection db;

    public DepartmentDAO(DBConnection db) {
        this.db = db;
    }

    // ===== Отримати всі відділи =====
    public List<Department> findAll() throws SQLException {
        String sql = "SELECT id, name, phone FROM department";

        try (Connection c = db.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            List<Department> list = new ArrayList<>();

            while (rs.next()) {
                list.add(new Department(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone")
                ));
            }
            return list;
        }
    }

    // ===== Отримати відділ по id =====
    public Department findById(int id) throws SQLException {
        String sql = "SELECT id, name, phone FROM department WHERE id = ?";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Department(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("phone")
                    );
                }
                return null;
            }
        }
    }
}
