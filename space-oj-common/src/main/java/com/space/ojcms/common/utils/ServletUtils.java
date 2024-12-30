package com.space.ojcms.common.utils;

import cn.hutool.core.util.ObjectUtil;
import com.space.ojcms.common.context.AuthenticationContextHolder;
import com.space.ojcms.common.enums.RoleEnums;
import com.space.ojcms.model.LoginUser;
import com.space.ojcms.model.entity.SysUser;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 15:59
 */
public class ServletUtils {
    public static ServletRequestAttributes getServletRequestAttributes() {
        /* 能够获取请求上下文信息的类 */
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        return (ServletRequestAttributes) requestAttributes;
    }

    public static HttpServletRequest getRequest() {
        return getServletRequestAttributes().getRequest();
    }

    public static HttpServletResponse getResponse() {
        return getServletRequestAttributes().getResponse();
    }

    public static HttpSession getSession() {
        return getRequest().getSession();
    }

    public static SysUser getLoginUser() {
        LoginUser loginUser = AuthenticationContextHolder.getContext();
        return loginUser == null ? null : loginUser.getUser();
    }

    public static boolean isAdmin() {
        SysUser loginUser = getLoginUser();
        return !ObjectUtil.isNull(loginUser) && (RoleEnums.ADMIN.getRole().equals(loginUser.getRole()));
    }
}
