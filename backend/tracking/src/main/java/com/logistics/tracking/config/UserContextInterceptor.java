package com.logistics.tracking.config;

import com.logistics.tracking.security.UserContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class UserContextInterceptor implements HandlerInterceptor {

    private static final ThreadLocal<UserContext> contextHolder = new ThreadLocal<>();

    public static UserContext getCurrentUser() {
        return contextHolder.get();
    }

    public static void clear() {
        contextHolder.remove();
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        String user = request.getHeader("X-User");
        String role = request.getHeader("X-Role");
        String branch = request.getHeader("X-Branch");
        String region = request.getHeader("X-Region");

        if (user != null) {
            UserContext context = new UserContext(
                    user,
                    role,
                    branch != null ? Long.valueOf(branch) : null,
                    region != null ? Long.valueOf(region) : null
            );
            contextHolder.set(context);
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {
        clear();
    }
}
