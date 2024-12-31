package com.space.ojcms.judge.strategy.manager;

import com.space.ojcms.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.judge.strategy.impl.JavaLanguageJudgeStrategy;
import com.space.ojcms.judge.strategy.impl.PythonLanguageJudgeStrategy;
import com.space.ojcms.model.entity.QuestionSubmit;
import com.space.ojcms.judge.strategy.IJudgeStrategy;
import com.space.ojcms.judge.strategy.context.JudgeContext;
import com.space.ojcms.judge.strategy.impl.CppLanguageJudgeStrategy;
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
