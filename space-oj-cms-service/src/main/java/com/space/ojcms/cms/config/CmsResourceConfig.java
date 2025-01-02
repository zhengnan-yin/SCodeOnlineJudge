package com.space.ojcms.cms.config;

import com.space.ojcms.common.interceptors.GatewayHeaderInterceptor;
import com.space.ojcms.common.interceptors.LoginInterceptors;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2025/1/2 9:46
 */
@Configuration
public class CmsResourceConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new GatewayHeaderInterceptor())
                .addPathPatterns("/*").order(0);

        List<String> urls = new ArrayList<>();
        urls.add("/article/**");
        urls.add("/tag/**");
        List<String> excludeUrls = new ArrayList<>();
        excludeUrls.add("/article/detail/*");
        excludeUrls.add("/article/list");
        excludeUrls.add("/tag/list");
        excludeUrls.add("/tag/detail/*");
        excludeUrls.add("/tag/treeList");
        registry.addInterceptor(new LoginInterceptors())
                .addPathPatterns(urls)
                .excludePathPatterns(excludeUrls)
                .order(1);
    }
}
