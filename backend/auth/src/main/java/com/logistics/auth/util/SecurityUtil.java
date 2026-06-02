package com.logistics.auth.util;

import com.logistics.auth.security.UserContext;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public static UserContext getCurrentUser() {

        Object principal = SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        return (UserContext) principal;
    }
           
    public static Long getCurrentUserId() {

        UserContext user =
                getCurrentUser();

        return user != null
                ? user.getUserId()
                : null;
    }


    
    public static boolean isSuperAdmin() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_SUPER_ADMIN"));
    }
}
