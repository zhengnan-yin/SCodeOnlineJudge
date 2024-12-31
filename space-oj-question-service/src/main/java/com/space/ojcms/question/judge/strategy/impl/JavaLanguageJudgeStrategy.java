package com.space.ojcms.question.judge.strategy.impl;

import cn.hutool.json.JSONUtil;
import com.space.ojcms.model.bo.JudgeCase;
import com.space.ojcms.model.bo.JudgeConfig;
import com.space.ojcms.model.entity.Question;
import com.space.ojcms.question.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.question.judge.strategy.IJudgeStrategy;
import com.space.ojcms.question.judge.strategy.context.JudgeContext;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 10:15
 */
@Slf4j
public class JavaLanguageJudgeStrategy implements IJudgeStrategy {
    @Override
    public JudgeInfo judge(JudgeContext context) {
        Question question = context.getQuestion();
        /* 获取用例信息 */
        List<JudgeCase> judgeCase = JSONUtil.toList(JSONUtil.toJsonStr(question.getJudgeCase()), JudgeCase.class);
        // 沙箱运行出的结果
        List<String> outputList = context.getOutputList();
        /* 正确答案--即用例中事先设定的值 */
        List<String> answerList = judgeCase.stream().map(JudgeCase::getOutput).collect(Collectors.toList());
        JudgeInfo judgeInfo = context.getJudgeInfo();
        /* 获取沙箱执行时间 */
        Long time = judgeInfo.getTime();
        /* 获取消耗内存 */
        Long memory = judgeInfo.getMemory();

        /* 判断用例数量是否和沙箱返回的数量一致 */
        if (answerList.size() != outputList.size()) {
            judgeInfo.setExecuteMessage("Answer counts error");
            return judgeInfo;
        }

        /* 遍历--逐个比较答案 */
        for (int i = 0; i < answerList.size(); i++) {
            String rightAnswer = answerList.get(i);
            String sandBoxAnswer = outputList.get(i);
            if (!rightAnswer.equals(sandBoxAnswer)) {
                judgeInfo.setExecuteMessage("Bad answer");
                return judgeInfo;
            }
        }

        /* 判断时间、内存是否符合要求 */
        JudgeConfig judgeConfig = question.getJudgeConfig();
        int timeLimit = judgeConfig.getTimeLimit();
        int memoryLimit = judgeConfig.getMemoryLimit();
        if (memory > memoryLimit) {
            judgeInfo.setExecuteMessage("Out of memory");
            return judgeInfo;
        }
        if (time > timeLimit) {
            judgeInfo.setExecuteMessage("Time out");
            return judgeInfo;
        }
        judgeInfo.setExecuteMessage("success");
        return judgeInfo;
    }
}
