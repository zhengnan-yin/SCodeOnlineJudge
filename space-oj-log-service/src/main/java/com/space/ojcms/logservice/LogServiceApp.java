package com.space.ojcms.logservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan(basePackages = "com.space.ojcms.logservice.mapper")
@ComponentScan(basePackages = "com.space.ojcms")
@EnableWebMvc
public class LogServiceApp {
    public static void main(String[] args) {
        SpringApplication.run(LogServiceApp.class, args);
    }
}

