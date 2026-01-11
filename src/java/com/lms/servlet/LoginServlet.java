package com.lms.servlet;

import com.lms.dao.UserDAO;
import com.lms.model.User;
import com.lms.util.PasswordUtil;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // 🔒 Basic validation
        if (email == null || password == null || role == null ||
            email.isEmpty() || password.isEmpty() || role.isEmpty()) {
            response.sendRedirect("login.html?error=MissingFields");
            return;
        }

        UserDAO userDAO = new UserDAO();
        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = userDAO.loginUser(email, hashedPassword, role);

        if (user != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getName());
            session.setAttribute("role", user.getRole());

            // 🚦 Role-based redirect
            if ("TEACHER".equals(user.getRole())) {
                response.sendRedirect("teacher-dashboard.html");
            } else {
                response.sendRedirect("student-dashboard.html");
            }

        } else {
            response.sendRedirect("login.html?error=InvalidCredentials");
        }
    }
}
