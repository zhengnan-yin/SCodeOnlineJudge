package com.space.ojcms.gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2025/1/2 9:27
 */
@Component
@Slf4j
public class RequestGlobalFilter implements GlobalFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        /* 获取 ServerHttpRequest */
        ServerHttpRequest request = exchange.getRequest();
        /* 向 ServerHttpRequest 的头中添加信息，并返回新的 ServerHttpRequest */
        ServerHttpRequest newRequest = request.mutate().header("GatewaySecret", "space").build();
        /* 把新的 ServerHttpRequest 放在一个新的 ServerWebExchange 对象中 */
        ServerWebExchange newExchange = exchange.mutate().request(newRequest).build();
        /* 放行 */
        return chain.filter(newExchange);
    }

    @Override
    public int getOrder() {
        return -999;
    }
}
