package com.space.ojcms.model;

import com.space.ojcms.model.entity.SysUser;
import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 10:30
 */
@Data
public class LoginUser {
    private Long userId;
    private String username;
    private String role;
    private SysUser user;
    /* 登录 token */
    private String token;
    /* 登录时间 */
    private Long loginTime;
    /* 过期时间 */
    private Long expireTime;
}
