package com.space.ojcms.common.interceptors;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpStatus;
import cn.hutool.json.JSONUtil;
import com.space.ojcms.common.constants.LoginConstants;
import com.space.ojcms.common.context.AuthenticationContextHolder;
import com.space.ojcms.common.utils.SpringUtils;
import com.space.ojcms.model.LoginUser;
import com.space.ojcms.model.R;
import com.space.ojcms.common.token.TokenService;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 16:24
 */
public class LoginInterceptors implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        TokenService tokenService = SpringUtils.getBean("tokenService");
        /* 获取登录信息 */
        LoginUser loginUser = tokenService.getLoginUser(request);
        if (ObjectUtil.isNull(loginUser)) {
            PrintWriter writer = response.getWriter();
            writer.println(JSONUtil.toJsonStr(R.fail(HttpStatus.HTTP_UNAUTHORIZED, LoginConstants.USER_NOT_LOGIN)));
            return false;
        }
        /* Token续签 */
        tokenService.verifyToken(loginUser);
        /* 保存登录信息到 ThreadLocal */
        AuthenticationContextHolder.setContext(loginUser);
        return true;
    }

    /**
     * 退出拦截器时，手动删除 ThreadLocal 中的数据，防止内存泄漏
     * @param request
     * @param response
     * @param handler
     * @param ex
     * @throws Exception
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        AuthenticationContextHolder.removeContext();
    }
}
