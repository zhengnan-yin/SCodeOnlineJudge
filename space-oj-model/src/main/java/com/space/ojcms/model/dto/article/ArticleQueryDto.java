package com.space.ojcms.model.dto.article;

import lombok.Data;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/13 9:08
 */
@Data
public class ArticleQueryDto {
    private String keyWord;
    private String username;
    private String startTime;
    private String endTime;
    private List<Long> tagIds;
    /**
     * -1   全部
     * 0    待审核
     * 1    已拒绝
     * 2    已发布
     * 3    草稿箱
     * 4    回收站
     * 5    我的
     */
    private Integer code = -1;
    private String createBy;
}
