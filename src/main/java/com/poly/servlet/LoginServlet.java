package com.poly.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.poly.dao.UserDAO;
import com.poly.daoImpl.UserDAOImpl;
import com.poly.entity.User;
// Giả định AuthFilter vẫn tồn tại để lấy SECURITY_URI
import com.poly.filter.AuthFilter;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDAO dao = new UserDAOImpl();
        User user = dao.findById(username);

        if (user == null) {
            req.setAttribute("message", "Invalid username");
        } else if (!user.getPassword().equals(password)) {
            req.setAttribute("message", "Invalid password");
        } else {
            // Đăng nhập thành công
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            // Xóa URI bảo mật và chuyển hướng đến đó (nếu có)
            String securityUri = (String) session.getAttribute(AuthFilter.SECURITY_URI);
            session.removeAttribute(AuthFilter.SECURITY_URI);

            if (securityUri != null) {
                resp.sendRedirect(securityUri);
                return;
            }

            // Nếu KHÔNG có trang bảo mật, chuyển hướng đến trang chủ /index.jsp
            // Giả định /video/list forward đến index.jsp hoặc dùng index.jsp trực tiếp
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}