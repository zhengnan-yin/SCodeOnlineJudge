package com.space.ojcms.publicservice.config;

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
public class PublicResourceConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new GatewayHeaderInterceptor())
                .addPathPatterns("/*").order(0);

        List<String> urls = new ArrayList<>();
        urls.add("/common/**");
        registry.addInterceptor(new LoginInterceptors())
                .addPathPatterns(urls)
                .order(1);
    }
}
