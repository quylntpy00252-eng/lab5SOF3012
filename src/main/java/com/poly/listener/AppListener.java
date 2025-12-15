package com.poly.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener { // [cite: 139]

    private static final String COUNTER_FILE = "visitors.txt";
    private ServletContext context;

    // Khởi tạo Context (Khi ứng dụng được deploy)
    @Override
    public void contextInitialized(ServletContextEvent sce) { // [cite: 145]
        context = sce.getServletContext();

        // 1. Đọc số đếm từ file lưu trữ
        Integer visitors = 0;
        try {
            Path filePath = Path.of(context.getRealPath("/webapp/" + COUNTER_FILE));
            if (Files.exists(filePath)) {
                String content = Files.readString(filePath).trim();
                visitors = Integer.parseInt(content);
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Lỗi khi đọc file visitors.txt: " + e.getMessage());
        }

        // 2. Chia sẻ qua application scope [cite: 146, 147]
        context.setAttribute("visitors", visitors);
        System.out.println("Application Context initialized. Visitors loaded: " + visitors);
    }

    // Hủy Context (Khi ứng dụng được undeploy)
    @Override
    public void contextDestroyed(ServletContextEvent sce) { // [cite: 149]
        // 1. Lấy số đếm từ application scope
        Integer visitors = (Integer) context.getAttribute("visitors");
        if (visitors == null) return;

        // 2. Lưu số đếm trở lại nguồn lưu trữ (file)
        try {
            Path filePath = Path.of(context.getRealPath("/webapp/" + COUNTER_FILE));
            Files.writeString(filePath, visitors.toString());
        } catch (IOException e) {
            System.err.println("Lỗi khi lưu file visitors.txt: " + e.getMessage());
        }
        System.out.println("Application Context destroyed. Visitors saved: " + visitors);
    }

    // Khi một Session mới được tạo (Khách truy cập mới)
    @Override
    public void sessionCreated(HttpSessionEvent se) { // [cite: 148]
        ServletContext app = se.getSession().getServletContext();
        Integer visitors = (Integer) app.getAttribute("visitors");

        // 1. Tăng số đếm lên 1 [cite: 131, 132]
        if (visitors != null) {
            visitors++;
            // 2. Chia sẻ trở lại vào application scope
            app.setAttribute("visitors", visitors);
            System.out.println("Session created. New visitor count: " + visitors);
        }
    }

    // sessionDestroyed (có thể để trống)
}