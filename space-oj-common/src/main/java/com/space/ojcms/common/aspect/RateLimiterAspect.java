package com.space.ojcms.common.aspect;

import com.space.ojcms.common.annotations.RateLimiter;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.enums.RateLimitType;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.common.utils.IpUtils;
import com.space.ojcms.common.utils.ServletUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/11 15:26
 */
@Component
@Aspect
@Slf4j
public class RateLimiterAspect {
    @Resource
    RedisTemplate redisTemplate;
    @Resource
    RedisScript rateLimiterScript;

    @Before("@annotation(rateLimiter)")
    public void doBefore(JoinPoint joinPoint, RateLimiter rateLimiter) {
        /* 限流时间 */
        int time = rateLimiter.time();
        /* 限流次数 */
        int count = rateLimiter.count();
        /* key的形式： rate_limit:com.space.ojcms.controller.CaptchaController-getCaptcha */
        String key = handleKey(joinPoint, rateLimiter);
        List<String> keys = Collections.singletonList(key);
        long currCount = (long) redisTemplate.execute(rateLimiterScript, keys, time, count);
        if (currCount > count) {
            throw new ServiceException("对不起，访问过于频繁，请稍等再试");
        }
    }


    private String handleKey(JoinPoint joinPoint, RateLimiter rateLimiter) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        /* 获取类名 */
        String className = method.getDeclaringClass().getName();
        /* 获取方法名 */
        String methodName = method.getName();
        /* 限流类型 */
        RateLimitType rateLimitType = rateLimiter.limitType();
        if (rateLimitType.equals(RateLimitType.IP)) {
            return CommonCacheConstants.RATE_LIMIT_KEY_PREFIX + IpUtils.getIpAddr(ServletUtils.getRequest()) + "-"  +className + "-" + methodName;
        }
        return CommonCacheConstants.RATE_LIMIT_KEY_PREFIX + className + "-" + methodName;
    }
}
