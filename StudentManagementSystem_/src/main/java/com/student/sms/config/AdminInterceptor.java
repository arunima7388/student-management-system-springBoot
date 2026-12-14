package com.student.sms.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class AdminInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        if (path.startsWith("/admin") && !path.equals("/admin/login") && !path.equals("/admin/login/")) {
            if (!Boolean.TRUE.equals(request.getSession().getAttribute("ADMIN_LOGGED_IN"))) {
                response.sendRedirect("/admin/login");
                return false;
            }
        }
        return true;
    }
}
