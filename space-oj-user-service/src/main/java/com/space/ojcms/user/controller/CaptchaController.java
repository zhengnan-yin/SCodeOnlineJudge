package com.space.ojcms.user.controller;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FastByteArrayOutputStream;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.code.kaptcha.Producer;
import com.space.ojcms.common.annotations.RateLimiter;
import com.space.ojcms.common.config.SpaceConfig;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.model.R;
import com.space.ojcms.model.entity.SysConfig;
import com.space.ojcms.user.service.ISysConfigService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/10 15:29
 */
@RestController
public class CaptchaController {
    @Resource
    RedisUtils redisUtils;

    @Resource(name = "captchaProducer")
    Producer captchaProducer;

    @Resource(name = "captchaProducerMath")
    Producer captchaProducerMath;

    @Resource
    ISysConfigService sysConfigService;

    private final static int CAPTCHA_EXPIRE_TIME = 2;


    @GetMapping("/captchaImage")
    @RateLimiter
    public R getCaptcha() {
        R ok = R.ok();
        /* uuid是提供给用户查找正确验证的 key */
        String uuid = IdUtil.simpleUUID();
        /* 保存验证码 */
        String captchaKey = CommonCacheConstants.CAPTCHA_CODE_PREFIX + uuid;
        /* 提供验证码图片 Base64 格式 */
        /* 图片内容 */
        String capStr = null;
        /* 正确的验证码 */
        String code = null;

        String captchaType = SpaceConfig.getCaptchaType();
        BufferedImage image = null;

        if ("math".equals(captchaType)) {
            /* 创建一个数值运算图片 1+3=?@4 */
            String capText = captchaProducerMath.createText();
            capStr = capText.substring(0, capText.lastIndexOf("@"));
            code = capText.substring(capText.lastIndexOf("@") + 1);
            image = captchaProducerMath.createImage(capStr);
        } else if ("char".equals(captchaType)) {
            capStr = code = captchaProducer.createText();
            image = captchaProducerMath.createImage(capStr);
        }

        /* 保存验证码结果到 redis ，默认 2 分钟 */
        redisUtils.setCacheObject(captchaKey, code, CAPTCHA_EXPIRE_TIME, TimeUnit.MINUTES);

        /* 转换流写信息 */
        FastByteArrayOutputStream os = new FastByteArrayOutputStream();
        try {
            ImageIO.write(image, "jpg", os);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ok.put("uuid", uuid);
        ok.put("img", Base64.encode(os.toByteArray()));
        /* 查询是否开启了验证码验证 */
        SysConfig config = redisUtils.getCacheObject(CommonCacheConstants.CAPTCHA_KEY_PREFIX + CommonCacheConstants.CAPTCHA_KEY);
        if (ObjectUtil.isNull(config)) {
            config = sysConfigService.getOne(
                    Wrappers.lambdaQuery(SysConfig.class)
                            .eq(SysConfig::getConfigKey, CommonCacheConstants.CAPTCHA_KEY)
            );
            redisUtils.setCacheObject(CommonCacheConstants.CAPTCHA_KEY_PREFIX + CommonCacheConstants.CAPTCHA_KEY, config);
        }
        ok.put("captchaEnabled", config.getStatus());
        return ok;
    }
}
