package com.lms.servlet;

import com.lms.util.DBConnection;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/TestDB")
public class TestDB extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) {
        DBConnection.getConnection();
    }
}
