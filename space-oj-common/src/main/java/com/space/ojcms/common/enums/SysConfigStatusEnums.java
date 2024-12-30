package com.space.ojcms.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 9:09
 */
@Getter
@AllArgsConstructor
public enum SysConfigStatusEnums {
    ENABLE(1, "启用"),
    DISABLED(0, "停用");
    private Integer code;
    private String desc;
}
