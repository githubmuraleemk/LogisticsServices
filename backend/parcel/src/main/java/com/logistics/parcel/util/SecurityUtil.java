package com.logistics.parcel.util;

import com.logistics.parcel.config.UserContextInterceptor;
import com.logistics.parcel.security.UserContext;

public class SecurityUtil {

    public static UserContext getCurrentUser() {
        return UserContextInterceptor.getCurrentUser();
    }
    
    public static Long getCurrentUserId() {

        UserContext user =
                getCurrentUser();

        return user != null
                ? user.getUserId()
                : null;
    }
}
