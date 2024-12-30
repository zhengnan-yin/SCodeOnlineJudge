package com.space.ojcms.model.dto.submit;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 11:10
 */
@Data
public class QuestionSubmitAddDto {
    private Long questionId;
    private String language;
    private String code;
}
