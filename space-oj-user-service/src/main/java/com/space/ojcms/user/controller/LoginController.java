package com.space.ojcms.user.controller;

import cn.hutool.core.util.ObjectUtil;
import com.space.ojcms.common.enums.UserTypeEnums;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.common.utils.SignUtils;
import com.space.ojcms.model.LoginBody;
import com.space.ojcms.model.LoginUser;
import com.space.ojcms.model.R;
import com.space.ojcms.model.entity.SysUser;
import com.space.ojcms.user.service.authen.LoginService;
import com.space.ojcms.common.token.TokenService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 15:41
 */
@RestController
public class LoginController {
    @Resource
    LoginService loginService;
    @Resource
    SignUtils signUtils;
    @Resource
    TokenService tokenService;

    /**
     * 前台人员登录接口（user_type = 01）
     *
     * @param loginBody
     * @return
     */
    @PostMapping("/login")
    public R login(@RequestBody LoginBody loginBody) {
        R ok = R.ok();
        /* 生成一个 token 令牌 */
        String token = loginService.login(loginBody, UserTypeEnums.USER_TYPE_FRONT.getCode());
        ok.put("token", token);
        return ok;
    }

    /**
     * 后台人员登录接口（user_type = 00）
     *
     * @param loginBody
     * @return
     */
    @PostMapping("/aLogin")
    public R aLogin(@RequestBody LoginBody loginBody) {
        R ok = R.ok();
        /* 生成一个 token 令牌 */
        String token = loginService.login(loginBody, UserTypeEnums.USER_TYPE_BACKED.getCode());
        ok.put("token", token);
        return ok;
    }

    @GetMapping("/getInfo")
    public R getInfo() {
        SysUser loginUser = ServletUtils.getLoginUser();
        return R.ok(loginUser)
                .put("ifSign", loginUser == null ? null : signUtils.ifSign(loginUser.getUserId()))
                .put("signDays", loginUser == null ? 0L : signUtils.monthlySignDays(loginUser.getUserId()));
    }

    @GetMapping("/logout")
    public R logout() {
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        if (ObjectUtil.isNotNull(loginUser)) {
            tokenService.deleteLoginUser(loginUser);
            return R.ok();
        }
        return R.ok("未登录或token过期");
    }

}
