package com.space.ojcms.model.dto.article;

import lombok.Data;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/8 11:22
 */
@Data
public class ArticleAddDto {
    private String title;
    private String content;
    private String picture;
    private Integer isPublish;
    private String remark;
    private List<Long> tagIds;
}
