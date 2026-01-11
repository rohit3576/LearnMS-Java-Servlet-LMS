package com.lms.dao;

import com.lms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestDAO {

    // 🔹 Create Test (Teacher)
    public boolean createTest(int subjectId, String title, int duration, int totalMarks) {

        String sql = "INSERT INTO tests (subject_id, title, duration, total_marks) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, subjectId);
            ps.setString(2, title);
            ps.setInt(3, duration);
            ps.setInt(4, totalMarks);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔹 Get all available tests (Student)
    public List<Map<String, Object>> getAllTests() {

        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT id, title, duration, total_marks FROM tests";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> test = new HashMap<>();
                test.put("id", rs.getInt("id"));
                test.put("title", rs.getString("title"));
                test.put("duration", rs.getInt("duration"));
                test.put("totalMarks", rs.getInt("total_marks"));
                list.add(test);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 🔹 Get test duration (for timer)
    public int getTestDuration(int testId) {

        String sql = "SELECT duration FROM tests WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, testId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("duration");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
