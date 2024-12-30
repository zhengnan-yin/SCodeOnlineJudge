package com.space.ojcms.model.dto.tag;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/27 14:23
 */
@Data
public class TagAddDto {
    private Long parentId;
    private String tagName;
    private String remark;
}
