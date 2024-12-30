package com.space.ojcms.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 15:51
 */
@Getter
@AllArgsConstructor
public enum UserTypeEnums {
    USER_TYPE_FRONT("01", "前台用户"),
    USER_TYPE_BACKED("00", "后台用户");
    private String code;
    private String desc;
}
