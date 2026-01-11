package com.lms.servlet;

import com.lms.dao.QuestionDAO;
import com.lms.util.DBConnection;


import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SubmitTestServlet")
public class SubmitTestServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        // 🔐 Session validation
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.html");
            return;
        }

        int studentId = (int) session.getAttribute("userId");
        int testId = Integer.parseInt(req.getParameter("testId"));

        QuestionDAO dao = new QuestionDAO();
        List<Map<String, String>> questions = dao.getQuestionsByTest(testId);

        int score = 0;

        // 🧠 Evaluate answers
        for (Map<String, String> q : questions) {
            String qid = q.get("id");
            String correct = q.get("correct");
            String studentAnswer = req.getParameter("q" + qid);

            if (studentAnswer != null && studentAnswer.equals(correct)) {
                score++; // 1 mark per question
            }
        }

        // 💾 Save result
        String sql = "INSERT INTO results (test_id, student_id, score) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, testId);
            ps.setInt(2, studentId);
            ps.setInt(3, score);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace(); // ❗ never leave catch empty
        }

        // 📤 Send score back
        res.setContentType("application/json");
        res.getWriter().print("{\"score\": " + score + "}");
    }
}
