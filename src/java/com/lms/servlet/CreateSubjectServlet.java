package com.lms.servlet;

import com.lms.dao.SubjectDAO;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CreateSubjectServlet")
public class CreateSubjectServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String subjectName = request.getParameter("subjectName");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int teacherId = (int) session.getAttribute("userId");

        SubjectDAO dao = new SubjectDAO();
        boolean success = dao.createSubject(subjectName, teacherId);

        if (success) {
            response.sendRedirect("teacher-dashboard.html");
        } else {
            response.sendRedirect("create-subject.html?error=Failed");
        }
    }
}
