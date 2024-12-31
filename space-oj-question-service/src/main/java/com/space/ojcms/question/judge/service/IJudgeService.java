package com.space.ojcms.question.judge.service;

import com.space.ojcms.model.entity.QuestionSubmit;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 15:21
 */
public interface IJudgeService {
    /**
     * 判题
     * @param questionSubmitId 答题记录id
     * @return
     */
    QuestionSubmit doJudge(long questionSubmitId);
}
