package com.space.ojcms.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.io.File;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/7 9:31
 */
@Component
@ConfigurationProperties(prefix = "space")
public class SpaceConfig {
    /* 文件上传路径 */
    private static String profile;
    /* 验证码类型 */
    private static String captchaType;

    /* set 方法不能是 static，否则会注入失败！！！！！！ */
    public void setProfile(String profile) {
        SpaceConfig.profile = profile;
    }

    public static String getProfile() {
        return profile;
    }

    public static String getUploadPath() {
        return getProfile() + File.separator + "avatar";
    }

    public void setCaptchaType(String captchaType) {
        SpaceConfig.captchaType = captchaType;
    }

    public static String getCaptchaType() {
        return captchaType;
    }
}
