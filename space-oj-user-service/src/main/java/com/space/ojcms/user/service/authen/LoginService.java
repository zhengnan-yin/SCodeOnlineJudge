package com.space.ojcms.user.service.authen;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.constants.LoginConstants;
import com.space.ojcms.common.enums.DelFlagEnums;
import com.space.ojcms.common.enums.EnableEnums;
import com.space.ojcms.common.enums.SysConfigStatusEnums;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.common.token.TokenService;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.model.LoginBody;
import com.space.ojcms.model.LoginUser;
import com.space.ojcms.model.entity.SysConfig;
import com.space.ojcms.user.mapper.SysLoginMapper;
import com.space.ojcms.user.service.ISysConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 15:42
 */
@Service
public class LoginService {
    @Resource
    SysLoginMapper loginMapper;
    @Resource
    TokenService tokenService;
    @Resource
    RedisUtils redisUtils;
    @Resource
    ISysConfigService sysConfigService;

    public String login(LoginBody loginBody, String userType) {
        /* 查询是否开启了验证码验证 */
        SysConfig config = redisUtils.getCacheObject(CommonCacheConstants.CAPTCHA_KEY_PREFIX + CommonCacheConstants.CAPTCHA_KEY);
        if (ObjectUtil.isNull(config)) {
            config = sysConfigService.getOne(
                    Wrappers.lambdaQuery(SysConfig.class)
                            .eq(SysConfig::getConfigKey, CommonCacheConstants.CAPTCHA_KEY)
            );
            redisUtils.setCacheObject(CommonCacheConstants.CAPTCHA_KEY_PREFIX + CommonCacheConstants.CAPTCHA_KEY, config);
        }
        /* 校验验证码 */
        if (config.getStatus().equals(SysConfigStatusEnums.ENABLE.getCode())) {
            validateCaptchaCode(loginBody.getUuid(), loginBody.getCode());
        }
        /* 查找用户名密码相同的记录 */
        LoginUser user = loginMapper.loadUserByUsername(loginBody.getUsername(), userType);
        if (ObjectUtil.isNull(user)) {
            throw new ServiceException(LoginConstants.USER_NAME_ERROR);
        }
        if (user.getUser().getDelFlag().equals(DelFlagEnums.DELETE.getCode())) {
            throw new ServiceException(LoginConstants.USER_DELETE_ERROR);
        }
        if (user.getUser().getStatus().equals(EnableEnums.DISABLED.getCode())) {
            throw new ServiceException(LoginConstants.USER_DISABLED_ERROR);
        }
        // BCrypt 加密
        if (!BCrypt.checkpw(loginBody.getPassword(), user.getUser().getPassword())) {
            throw new ServiceException(LoginConstants.USER_PASSWORD_ERROR);
        }
        /* 密码脱敏 */
        user.getUser().setPassword(null);
        return tokenService.createToken(user);
    }

    /**
     * 校验验证码
     *
     * @param uuid
     * @param code
     */
    private void validateCaptchaCode(String uuid, String code) {
        String captchaKey = CommonCacheConstants.CAPTCHA_CODE_PREFIX + (uuid == null ? "" : uuid);
        String rightCode = redisUtils.getCacheObject(captchaKey);
        if (StrUtil.isBlank(rightCode)) {
            throw new ServiceException("验证码过期");
        }
        if (StrUtil.isBlank(code) || !code.equalsIgnoreCase(rightCode)) {
            throw new ServiceException("验证码无效，请重试");
        }
    }

}
