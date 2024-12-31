package com.space.ojcms.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * 文档相关配置
 * @Author: leoyin
 * @Description:
 * @Date 2024/6/11 9:55
 */
//@Configuration
//@EnableSwagger2
public class Knife4jConfig {
    @Bean
    public Docket swaggerDocket() {
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(new ApiInfoBuilder()
                        .title("SpaceOJ-CMS系统接口")
                        .description("项目接口文档")
                        .termsOfServiceUrl("http://127.0.0.1:8081")
                        .contact(new Contact("南哥", "http://space.io", "123@qq.com"))
                        .version("v1.0")
                        .build())
                .groupName("演示实例接口")
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.space.ojcms.**.controller"))
                .paths(PathSelectors.any())
                .build();
    }
}
