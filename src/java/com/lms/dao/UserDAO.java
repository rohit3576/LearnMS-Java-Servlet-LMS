package com.lms.dao;

import com.lms.model.User;
import com.lms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // 🔹 Register User
    public boolean registerUser(User user) {

        String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();
        if (con == null) {
            throw new RuntimeException("❌ DB connection is NULL in registerUser()");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔹 Login User
    public User loginUser(String email, String password, String role) {

        String sql = "SELECT * FROM users WHERE email = ? AND password = ? AND role = ?";

        Connection con = DBConnection.getConnection();
        if (con == null) {
            throw new RuntimeException("❌ DB connection is NULL in loginUser()");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("role")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // 🔹 Check if email already exists
    public boolean isEmailExists(String email) {

        String sql = "SELECT id FROM users WHERE email = ?";

        Connection con = DBConnection.getConnection();
        if (con == null) {
            throw new RuntimeException("❌ DB connection is NULL in isEmailExists()");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
