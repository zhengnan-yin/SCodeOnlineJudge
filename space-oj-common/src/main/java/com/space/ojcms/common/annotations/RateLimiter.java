package com.space.ojcms.common.annotations;

import com.space.ojcms.common.enums.RateLimitType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/11 15:21
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimiter {
    /* 限流时间 */
    int time() default 60;
    /* 限流次数 */
    int count() default 10;
    /* 限流类型 */
    RateLimitType limitType() default RateLimitType.IP;
}
