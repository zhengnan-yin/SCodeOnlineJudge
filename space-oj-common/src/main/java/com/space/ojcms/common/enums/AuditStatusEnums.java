package com.space.ojcms.common.enums;

import lombok.Getter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 16:17
 */
@Getter
public enum AuditStatusEnums {
    WAIT(0, "待审核"),
    SUCCESS(1, "通过"),
    REFUSE(2, "拒绝");
    private int code;
    private String desc;

    AuditStatusEnums(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
