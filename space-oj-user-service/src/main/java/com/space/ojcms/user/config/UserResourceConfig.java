package com.space.ojcms.user.config;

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
public class UserResourceConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new GatewayHeaderInterceptor())
                .addPathPatterns("/*").order(0);

        List<String> urls = new ArrayList<>();
        urls.add("/op/**");
        urls.add("/getInfo");
        urls.add("/logout");
        List<String> excludeUrls = new ArrayList<>();
        excludeUrls.add("/op/register");
        excludeUrls.add("/op/detail/*");
        excludeUrls.add("/op/list");
        registry.addInterceptor(new LoginInterceptors())
                .addPathPatterns(urls)
                .excludePathPatterns(excludeUrls)
                .order(1);
    }
}
