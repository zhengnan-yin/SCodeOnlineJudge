package com.space.ojcms.model;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 15:45
 */
@Data
public class LoginBody {
    private String username;
    private String password;
    private String uuid;
    private String code;
}
