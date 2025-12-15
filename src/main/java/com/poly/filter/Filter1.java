package com.poly.filter;

import jakarta.servlet.*;
import java.io.IOException;

public class Filter1 implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Đặt thuộc tính vào request [cite: 162]
        request.setAttribute("hello", "Tôi là filter 1");
        System.out.println("Filter1: Đã set thuộc tính 'hello'");

        chain.doFilter(request, response);
    }
}