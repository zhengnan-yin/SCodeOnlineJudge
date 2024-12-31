package com.space.ojcms.publicservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan(basePackages = "com.space.ojcms.publicservice.mapper")
@EnableFeignClients("com.space.ojcms.feignclientserivce")
@ComponentScan(basePackages = "com.space.ojcms")
@EnableWebMvc
public class PublicServiceApp {
    public static void main(String[] args) {
        SpringApplication.run(PublicServiceApp.class, args);
    }
}

