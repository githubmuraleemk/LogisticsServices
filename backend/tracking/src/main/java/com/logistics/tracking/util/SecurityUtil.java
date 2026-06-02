package com.logistics.tracking.util;

import com.logistics.tracking.config.UserContextInterceptor;
import com.logistics.tracking.security.UserContext;

public class SecurityUtil {

    public static UserContext getCurrentUser() {
        return UserContextInterceptor.getCurrentUser();
    }
}
