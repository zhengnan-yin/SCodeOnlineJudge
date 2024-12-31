package com.space.ojcms.question.judge.strategy.impl;

import com.space.ojcms.question.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.question.judge.strategy.IJudgeStrategy;
import com.space.ojcms.question.judge.strategy.context.JudgeContext;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 10:15
 */
@Slf4j
public class PythonLanguageJudgeStrategy implements IJudgeStrategy {
    @Override
    public JudgeInfo judge(JudgeContext context) {
        log.info("Python判题策略");
        return null;
    }
}
