package com.space.ojcms.question.judge.strategy.manager;

import com.space.ojcms.model.entity.QuestionSubmit;
import com.space.ojcms.question.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.question.judge.strategy.IJudgeStrategy;
import com.space.ojcms.question.judge.strategy.context.JudgeContext;
import com.space.ojcms.question.judge.strategy.impl.CppLanguageJudgeStrategy;
import com.space.ojcms.question.judge.strategy.impl.JavaLanguageJudgeStrategy;
import com.space.ojcms.question.judge.strategy.impl.PythonLanguageJudgeStrategy;
import org.springframework.stereotype.Service;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 10:23
 */
@Service
public class JudgeManager {
    public JudgeInfo judge(JudgeContext context) {
        QuestionSubmit submit = context.getQuestionSubmit();
        String language = submit.getLanguage();
        IJudgeStrategy judgeStrategy = new JavaLanguageJudgeStrategy();
        if ("python".equalsIgnoreCase(language)) {
            judgeStrategy = new PythonLanguageJudgeStrategy();
        } else if ("cpp".equalsIgnoreCase(language)) {
            judgeStrategy = new CppLanguageJudgeStrategy();
        }
        return judgeStrategy.judge(context);
    }
}
