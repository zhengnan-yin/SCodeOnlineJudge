package com.space.ojcms.common.context;

import com.space.ojcms.model.LoginUser;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/9 14:34
 */
public class AuthenticationContextHolder {
    private static final ThreadLocal<LoginUser> context = new ThreadLocal<>();

    public static void setContext(LoginUser loginUser) {
        context.set(loginUser);
    }

    public static LoginUser getContext() {
       return context.get();
    }

    public static void removeContext() {
        context.remove();
    }
}
