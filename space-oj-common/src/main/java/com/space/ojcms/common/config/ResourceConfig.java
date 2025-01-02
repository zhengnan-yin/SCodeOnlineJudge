package com.space.ojcms.common.config;

import com.space.ojcms.common.constants.CommonConstants;
import com.space.ojcms.common.filter.CorsFilter;
import com.space.ojcms.common.filter.EncodingFilter;
import com.space.ojcms.common.interceptors.LoginInterceptors;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 13:39
 */
@Configuration
public class ResourceConfig implements WebMvcConfigurer {
    /**
     * 静态资源放行
     *
     * @param registry
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        /* 巨坑：addResourceHandler 参数严禁使用  File.separator 代替 / ！！！！！！！！！！！！！ */
        registry.addResourceHandler("/" + CommonConstants.FILE_PROFILE + "/**")
                .addResourceLocations("file:" + SpaceConfig.getProfile() + File.separator);
    }

//    /**
//     * 注册拦截器
//     *
//     * @param registry
//     */
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        List<String> urls = new ArrayList<>();
//        urls.add("/tag/**");
//        urls.add("/user/**");
//        urls.add("/article/**");
//        urls.add("/submit/**");
//        urls.add("/question/**");
//        urls.add("/log/**");
//        urls.add("/getInfo");
//        urls.add("/logout");
//        List<String> excludeUrls = new ArrayList<>();
//        excludeUrls.add("/tag/detail/*");
//        excludeUrls.add("/tag/treeList");
//        excludeUrls.add("/tag/list");
//
//        excludeUrls.add("/user/detail/*");
//        excludeUrls.add("/user/list");
//        excludeUrls.add("/user/register");
//
//        excludeUrls.add("/article/detail/*");
//        excludeUrls.add("/article/list");
//
//        excludeUrls.add("/question/detail/*");
//        excludeUrls.add("/question/list");
//        excludeUrls.add("/question/starTop");
//        registry.addInterceptor(new LoginInterceptors())
//                .addPathPatterns(urls)
//                .excludePathPatterns(excludeUrls)
//                .order(0);
//    }

    @Bean
    public FilterRegistrationBean<EncodingFilter> encodingFilter() {
        FilterRegistrationBean<EncodingFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new EncodingFilter());
        registrationBean.addUrlPatterns("/*");
        registrationBean.setOrder(1);
        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<CorsFilter> corsFilter() {
        FilterRegistrationBean<CorsFilter> registrationBean = new FilterRegistrationBean<>();
        // 注册过滤器
        registrationBean.setFilter(new CorsFilter());
        // /* 表示过滤所有请求
        registrationBean.addUrlPatterns("/*");
        // 设置过滤器顺序，值小的先走
        registrationBean.setOrder(0);
        return registrationBean;
    }
}
