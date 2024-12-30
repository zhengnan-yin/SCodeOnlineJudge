package com.space.ojcms.common.enums;

import lombok.Getter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:22
 */
@Getter
public enum CommonAuditEnums {
    ARTICLE(0, "文章"),
    COMMENT(1, "评论");
    private int code;
    private String desc;

    CommonAuditEnums(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static boolean checkAudit(int code) {
        CommonAuditEnums[] values = CommonAuditEnums.values();
        for (CommonAuditEnums enums : values) {
            if (enums.getCode() == code) {
                return true;
            }
        }
        return false;
    }
}
