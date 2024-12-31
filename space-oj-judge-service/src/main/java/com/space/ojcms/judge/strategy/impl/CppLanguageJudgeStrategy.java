package com.space.ojcms.judge.strategy.impl;

import com.space.ojcms.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.judge.strategy.context.JudgeContext;
import com.space.ojcms.judge.strategy.IJudgeStrategy;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 10:15
 */
@Slf4j
public class CppLanguageJudgeStrategy implements IJudgeStrategy {
    @Override
    public JudgeInfo judge(JudgeContext context) {
        log.info("Cpp判题策略");
        return null;
    }
}
