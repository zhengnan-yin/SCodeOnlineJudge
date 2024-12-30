package com.space.ojcms.model.dto.tag;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 9:09
 */
@Data
public class TagUpdateDto {
    private Long tagId;
    private Long parentId;
    private String tagName;
    private Integer status;
    private String updateBy;
    private String remark;
}
