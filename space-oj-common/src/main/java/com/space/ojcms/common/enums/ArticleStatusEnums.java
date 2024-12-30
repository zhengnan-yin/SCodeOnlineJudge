package com.space.ojcms.common.enums;

import lombok.Getter;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/13 9:12
 */
@Getter
public enum ArticleStatusEnums {
    ALL(-1, "全部"),
    WAIT_AUDIT(0, "待审核"),
    REFUSED(1, "已拒绝"),
    PUBLISHED(2, "已发布"),
    DRAFTS(3, "草稿箱"),
    RECYCLED(4, "回收站"),
    MINE(5, "我的");
    private int code;
    private String desc;

    ArticleStatusEnums(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static boolean checkArticleStatus(int code) {
        ArticleStatusEnums[] values = ArticleStatusEnums.values();
        for (ArticleStatusEnums enums : values) {
            if (enums.getCode() == code) {
                return true;
            }
        }
        return false;
    }

}
