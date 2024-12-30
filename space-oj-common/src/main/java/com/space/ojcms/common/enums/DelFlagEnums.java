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
public enum DelFlagEnums {
    NORMAL(1, "正常"),
    DELETE(0, "删除");
    private Integer code;
    private String desc;
}
