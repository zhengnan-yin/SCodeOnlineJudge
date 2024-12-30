package com.space.ojcms.common.filter;

import javax.servlet.*;
import java.io.IOException;

/**
 * 编码字符集过滤器
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 13:35
 */
public class EncodingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        // 放行
        filterChain.doFilter(request, response);
    }
}
