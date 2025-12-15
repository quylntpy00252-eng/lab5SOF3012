package com.poly.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.poly.entity.User;
import java.io.IOException;

// Bộ lọc này bảo vệ các trang yêu cầu đăng nhập và phân quyền Admin
@WebFilter({
        "/admin/*",
        "/account/change-password",
        "/account/edit-profile",
        "/video/like/*",
        "/video/share/*"
})
public class AuthFilter implements Filter {

    // Hằng số public để lưu URI đang bị chặn
    public static final String SECURITY_URI = "securityUri";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");
        String uri = req.getRequestURI();

        // Điều kiện bảo mật:
        // 1. user == null: Yêu cầu đăng nhập
        // 2. uri.contains("/admin/") && !user.getAdmin(): Yêu cầu admin
        if (user == null || (uri.contains("/admin/") && !user.getAdmin())) {

            // Lưu lại URI đang cố gắng truy cập
            session.setAttribute(AuthFilter.SECURITY_URI, uri);

            // Chuyển hướng đến trang /login
            resp.sendRedirect(req.getContextPath() + "/login");
        } else {
            // Thỏa mãn điều kiện bảo mật, cho phép request tiếp tục
            chain.doFilter(request, response);
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}
    @Override
    public void destroy() {}
}