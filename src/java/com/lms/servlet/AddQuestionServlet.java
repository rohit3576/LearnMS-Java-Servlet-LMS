package com.lms.servlet;

import com.lms.dao.QuestionDAO;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddQuestionServlet")
public class AddQuestionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.html");
            return;
        }

        int testId = Integer.parseInt(request.getParameter("testId"));
        String question = request.getParameter("question");
        String a = request.getParameter("optionA");
        String b = request.getParameter("optionB");
        String c = request.getParameter("optionC");
        String d = request.getParameter("optionD");
        String correct = request.getParameter("correctOption");

        QuestionDAO dao = new QuestionDAO();
        boolean success = dao.addQuestion(testId, question, a, b, c, d, correct);

        if (success) {
            response.sendRedirect("add-questions.html?success=true");
        } else {
            response.sendRedirect("add-questions.html?error=true");
        }
    }
}
