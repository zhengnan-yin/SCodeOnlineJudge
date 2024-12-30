package com.space.ojcms.common.aspect;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.json.JSONUtil;
import com.space.ojcms.common.annotations.Idempotence;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.context.AuthenticationContextHolder;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.model.LoginUser;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/11 11:39
 */
@Component
@Aspect
@Order(1)
public class IdempotenceAspect {
    @Resource
    RedisUtils redisUtils;

    @Before("@annotation(idempotence)")
    public void doBefore(JoinPoint point, Idempotence idempotence) {
        /* 同一用户,限定时间内访问同一个接口，携带相同参数，将这 3 个数据作为 key 值保存（保存时采用md5加密） */
        LoginUser loginUser = AuthenticationContextHolder.getContext();
        String token = loginUser.getToken();
        String requestURI = ServletUtils.getRequest().getRequestURI();
        String args = JSONUtil.toJsonStr(point.getArgs());
        String key = SecureUtil.md5(StrUtil.format("{}-{}-{}", token, requestURI, args));
        if (redisUtils.hasKey(CommonCacheConstants.IDEMPOTENCE_KEY_PREFIX + key)) {
            throw new ServiceException(idempotence.message());
        }
        redisUtils.setCacheObject(CommonCacheConstants.IDEMPOTENCE_KEY_PREFIX + key, 0, idempotence.time(), TimeUnit.MILLISECONDS);
    }
}
