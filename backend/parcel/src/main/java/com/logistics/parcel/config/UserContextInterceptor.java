package com.logistics.parcel.config;

import com.logistics.parcel.security.UserContext;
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

    /*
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
    */
    
    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {

        String userId = request.getHeader("X-UserId");
        String user = request.getHeader("X-User");
        String role = request.getHeader("X-Role");
        String branch = request.getHeader("X-Branch");
        String region = request.getHeader("X-Region");
        
        System.out.println(
                "UserId = " + userId +
                ", User = " + user +
                ", Role = " + role +
                ", Branch =" + branch +
                ", Region =" + region);

        if (user != null) {

            UserContext context =
                    new UserContext(
                            userId != null
                                    ? Long.valueOf(userId)
                                    : null,
                            user,
                            role,
                            branch != null
                                    ? Long.valueOf(branch)
                                    : null,
                            region != null
                                    ? Long.valueOf(region)
                                    : null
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
