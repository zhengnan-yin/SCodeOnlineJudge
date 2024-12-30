package com.space.ojcms.model.dto.question;

import com.space.ojcms.model.bo.JudgeCase;
import com.space.ojcms.model.bo.JudgeConfig;
import lombok.Data;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/16 9:49
 */
@Data
public class QuestionAddDto {
    private String title;
    private List<String> tags;
    private String content;
    private String answer;
    private Integer level;
    /* 测试用例 */
    private List<JudgeCase> judgeCase;
    /* 判题配置 */
    private JudgeConfig judgeConfig;
    private String remark;
}
