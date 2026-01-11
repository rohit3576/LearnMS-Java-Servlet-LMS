package com.lms.servlet;

import com.lms.dao.TestDAO;
import com.lms.dao.QuestionDAO;
import com.google.gson.Gson;


import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/TakeTestServlet")
public class TakeTestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        // 🔐 Session + role check
        HttpSession session = req.getSession(false);
        if (session == null || !"STUDENT".equals(session.getAttribute("role"))) {
            res.sendRedirect("login.html");
            return;
        }

        // 📌 Get testId
        int testId = Integer.parseInt(req.getParameter("testId"));

        TestDAO testDAO = new TestDAO();
        QuestionDAO qDAO = new QuestionDAO();

        // 📦 Build response
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("duration", testDAO.getTestDuration(testId));
        responseMap.put("questions", qDAO.getQuestionsByTest(testId));

        // 📤 Send JSON
        res.setContentType("application/json");
        res.getWriter().print(new Gson().toJson(responseMap));
    }
}
