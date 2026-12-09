package com.falcon.jobportal.config;

import com.falcon.jobportal.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RememberMeInterceptor implements HandlerInterceptor {

    private final UserService userService;

    public RememberMeInterceptor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute(UserService.SESSION_EMAIL) != null) {
            return true;
        }
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return true;
        }
        for (Cookie cookie : cookies) {
            if ("cookie_email".equals(cookie.getName()) && cookie.getValue() != null && !cookie.getValue().isBlank()) {
                userService.findByEmail(cookie.getValue()).ifPresent(user ->
                        userService.populateSession(request.getSession(true), user)
                );
                break;
            }
        }
        return true;
    }
}
