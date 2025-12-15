package com.poly.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class VideoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Đây là nơi xử lý logic hiển thị video list, hiện tại chỉ forward về trang chủ.
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}