package com.lms.servlet;

import com.lms.dao.TestDAO;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AvailableTestsServlet")
public class AvailableTestsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"STUDENT".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.html");
            return;
        }

        TestDAO dao = new TestDAO();
        List<Map<String, Object>> tests = dao.getAllTests();

        response.setContentType("application/json");
        response.getWriter().print(new Gson().toJson(tests));
    }
}
