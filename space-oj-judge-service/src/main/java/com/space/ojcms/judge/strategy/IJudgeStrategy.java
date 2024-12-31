package com.space.ojcms.judge.strategy;

import com.space.ojcms.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.judge.strategy.context.JudgeContext;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 9:41
 */
public interface IJudgeStrategy {
    JudgeInfo judge(JudgeContext context);
}
