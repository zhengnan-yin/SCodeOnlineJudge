package com.space.ojcms.common.utils;

import cn.hutool.core.util.StrUtil;
import com.space.ojcms.common.constants.CommonCacheConstants;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/5 10:05
 */
@Component
public class SignUtils {
    @Resource
    RedisUtils redisUtils;

    /**
     * 判断某用户是否签到
     *
     * @param userId
     * @return
     */
    public boolean ifSign(LocalDate now, Long userId) {
        int year = now.getYear();
        int month = now.getMonthValue();
        int dayOfMonth = now.getDayOfMonth();
        String key = StrUtil.format("{}{}{}:{}", CommonCacheConstants.USER_SIGN_PREFIX, year, month, userId);
        if (!redisUtils.hasKey(key)) {
            return false;
        } else {
            return redisUtils.getBitMap(key, dayOfMonth);
        }
    }

    /**
     * 判断某用户当天是否签到
     *
     * @param userId
     * @return
     */
    public boolean ifSign(Long userId) {
        LocalDate now = LocalDate.now();
        return ifSign(now, userId);
    }


    /**
     * 用户当月签到数量
     * @param userId
     * @return
     */
    public Long monthlySignDays(Long userId) {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        String key = StrUtil.format("{}{}{}:{}", CommonCacheConstants.USER_SIGN_PREFIX, year, month, userId);
        if (!redisUtils.hasKey(key)) {
            return 0L;
        } else {
            return redisUtils.getBitMapCount(key);
        }
    }
}
