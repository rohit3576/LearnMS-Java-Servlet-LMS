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

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️⃣ Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        UserDAO userDAO = new UserDAO();

        // 2️⃣ Check if email already exists
        if (userDAO.isEmailExists(email)) {
            response.sendRedirect("register.html?error=EmailExists");
            return;
        }

        // 3️⃣ Hash password
        String hashedPassword = PasswordUtil.hashPassword(password);

        // 4️⃣ Create User object
        User user = new User(name, email, hashedPassword, role);

        // 5️⃣ Save user
        boolean success = userDAO.registerUser(user);

        // 6️⃣ Redirect based on result
        if (success) {
            response.sendRedirect("login.html?success=Registered");
        } else {
            response.sendRedirect("register.html?error=Failed");
        }
    }
}
