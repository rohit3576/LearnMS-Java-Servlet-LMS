package com.lms.servlet;

import com.lms.dao.TestDAO;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CreateTestServlet")
public class CreateTestServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.html");
            return;
        }

        int subjectId = Integer.parseInt(request.getParameter("subjectId"));
        String title = request.getParameter("title");
        int duration = Integer.parseInt(request.getParameter("duration"));
        int totalMarks = Integer.parseInt(request.getParameter("totalMarks"));

        TestDAO dao = new TestDAO();
        boolean success = dao.createTest(subjectId, title, duration, totalMarks);

        if (success) {
            response.sendRedirect("teacher-dashboard.html");
        } else {
            response.sendRedirect("create-test.html?error=Failed");
        }
    }
}
