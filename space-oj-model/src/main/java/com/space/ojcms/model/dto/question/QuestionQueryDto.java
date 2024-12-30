package com.space.ojcms.model.dto.question;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/16 15:18
 */
@Data
public class QuestionQueryDto {
    private Integer level;
    private String keyWord;
    private String tag;
}
