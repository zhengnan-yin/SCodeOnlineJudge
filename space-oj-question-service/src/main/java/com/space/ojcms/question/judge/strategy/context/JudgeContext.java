package com.space.ojcms.question.judge.strategy.context;

import com.space.ojcms.model.entity.Question;
import com.space.ojcms.model.entity.QuestionSubmit;
import com.space.ojcms.question.judge.codesandbox.model.JudgeInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 9:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JudgeContext {
    /* 沙箱运行结果 */
    private List<String> outputList;
    /* 题目信息 */
    private Question question;
    /* 答题记录 */
    private QuestionSubmit questionSubmit;
    /* 程序执行信息 */
    private JudgeInfo judgeInfo;
}
