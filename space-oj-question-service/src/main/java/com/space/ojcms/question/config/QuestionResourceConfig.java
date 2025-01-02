package com.space.ojcms.question.config;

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
public class QuestionResourceConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new GatewayHeaderInterceptor())
                .addPathPatterns("/*").order(0);

        List<String> urls = new ArrayList<>();
        urls.add("/lib/**");
        urls.add("/submit/**");
        List<String> excludeUrls = new ArrayList<>();
        excludeUrls.add("/lib/detail/*");
        excludeUrls.add("/lib/list");
        excludeUrls.add("/lib/starTop");
        registry.addInterceptor(new LoginInterceptors())
                .addPathPatterns(urls)
                .excludePathPatterns(excludeUrls)
                .order(1);
    }
}
