package com.space.ojcms.common.token;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.model.LoginUser;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/9 11:19
 */
@Service
@ConfigurationProperties(prefix = "space.token")
@Setter
public class TokenService {
    @Resource
    RedisUtils redisUtils;

    private int timeout;

    private String header;

    private String secret;

    /* 分钟 */
    private static final int MINUTE_UNIT = 1000 * 60;

    /**
     * 创建 token
     *
     * @param user
     * @return
     */
    public String createToken(LoginUser user) {
        /* token 是一个 随机字符串 */
        String token = IdUtil.simpleUUID();
        user.setToken(token);
        /* 刷新 token */
        refreshToken(user);
        Map<String, Object> map = new HashMap<>();
        map.put("uuid-token", token);
        return JWTUtil.createToken(map, secret.getBytes());
    }

    /**
     * 刷新 token
     *
     * @param user
     */
    private void refreshToken(LoginUser user) {
        String tokenKey = getTokenKey(user.getToken());
        user.setLoginTime(System.currentTimeMillis());
        user.setExpireTime(System.currentTimeMillis() + timeout * MINUTE_UNIT);
        redisUtils.setCacheObject(tokenKey, user, timeout, TimeUnit.MINUTES);
    }

    /**
     * 获取 token 在 redis 中保存的 key
     *
     * @param uuid
     * @return
     */
    private String getTokenKey(String uuid) {
        return CommonCacheConstants.USER_LOGIN_TOKENS + uuid;
    }

    /**
     * 获取登录信息
     * @param request
     * @return
     */
    public LoginUser getLoginUser(HttpServletRequest request) {
        String token = getToken(request);
        if (StrUtil.isNotBlank(token)) {
            JWT jwt = null;
            try {
                jwt = JWTUtil.parseToken(token);
            } catch (Exception e) {
                throw new ServiceException("Token解析异常");
            }
            String uuid = (String) jwt.getPayload("uuid-token");
            String tokenKey = getTokenKey(uuid);
            return redisUtils.getCacheObject(tokenKey);
        }
        return null;
    }

    /**
     * 获取 jwt token
     * @param request
     * @return
     */
    private String getToken(HttpServletRequest request) {
        String token = request.getHeader(header);
        if (StrUtil.isNotBlank(token) && token.startsWith("Bearer ")) {
            token = token.replace("Bearer ", StrUtil.EMPTY);
        }
        return token;
    }

    /**
     * Token 续签
     * @param loginUser
     */
    public void verifyToken(LoginUser loginUser) {
        Long currentTime = System.currentTimeMillis();
        Long expireTime = loginUser.getExpireTime();
        if(expireTime - currentTime < 10 * MINUTE_UNIT) {
            refreshToken(loginUser);
        }
    }

    /**
     * 删除登录用户信息
     * @param loginUser
     */
    public void deleteLoginUser(LoginUser loginUser) {
        String token = loginUser.getToken();
        if (StrUtil.isNotBlank(token)) {
            String tokenKey = getTokenKey(token);
            redisUtils.delCacheObject(tokenKey);
        }
    }
}
