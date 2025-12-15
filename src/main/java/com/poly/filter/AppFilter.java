package com.poly.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.poly.daoImpl.LogDAOImpl;
import com.poly.entity.Log;
import com.poly.entity.User;
import java.io.IOException;
import java.util.Date;

@WebFilter("/*") // Lọc tất cả các request
public class AppFilter implements Filter {

    private LogDAOImpl logDAO;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logDAO = new LogDAOImpl();
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 1. Thiết lập chế độ mã hóa ký tự UTF-8
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // 2. Ghi nhận thông tin truy cập (Logging)
        try {
            User user = (User) req.getSession().getAttribute("user");

            Log log = new Log();
            log.setUrl(req.getRequestURI());
            log.setTime(new Date());

            if (user != null) {
                log.setUsername(user.getId());
            } else {
                log.setUsername("GUEST");
            }

            logDAO.create(log);
            System.out.println("BÀI 3: Đã ghi log truy cập: " + log.getUrl() + " bởi " + log.getUsername());

        } catch (Exception e) {
            System.err.println("BÀI 3: Lỗi Log truy cập: " + e.getMessage());
        }

        // Cho phép request tiếp tục
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}