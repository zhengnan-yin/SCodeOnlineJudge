package com.space.ojcms.common.interceptors;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.space.ojcms.model.R;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2025/1/2 9:39
 */
public class GatewayHeaderInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String header = request.getHeader("GatewaySecret");
        if (StrUtil.isNotBlank(header) && "space".equals(header)) {
            return true;
        }
        response.getWriter().println(JSONUtil.toJsonStr(R.fail(403, "权限不足")));
        return false;
    }
}
