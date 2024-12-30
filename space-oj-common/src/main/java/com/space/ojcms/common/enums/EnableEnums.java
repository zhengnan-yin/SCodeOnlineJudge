package com.space.ojcms.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 10:02
 */
@Getter
@AllArgsConstructor
public enum EnableEnums {
    ENABLED(1, "启用"),
    DISABLED(0, "停用");

    private Integer code;
    private String desc;

    public static boolean checkCode(Integer code) {
        EnableEnums[] values = EnableEnums.values();
        boolean flag = false;
        for (EnableEnums enums : values) {
            if (enums.getCode().equals(code)) {
                flag = true;
                break;
            }
        }
        return flag;
    }
}
