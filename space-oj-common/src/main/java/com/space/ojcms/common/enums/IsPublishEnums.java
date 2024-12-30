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
public enum IsPublishEnums {
    DRAFTS(0, "草稿"),
    PUBLISHED(1, "已发布"),
    RECYCLED(2, "回收站");
    private Integer code;
    private String desc;
}
