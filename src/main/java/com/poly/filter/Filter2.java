package com.poly.filter;

import jakarta.servlet.*;
import java.io.IOException;

public class Filter2 implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Lấy và in thuộc tính từ request [cite: 163]
        Object helloAttribute = request.getAttribute("hello");
        System.out.println("Filter2: Thuộc tính 'hello' = " + helloAttribute);

        chain.doFilter(request, response);
    }
}