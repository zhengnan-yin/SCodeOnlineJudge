package com.space.ojcms.question.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.submit.QuestionSubmitAddDto;
import com.space.ojcms.model.entity.QuestionSubmit;

/**
* @author Administrator
* @description 针对表【question_submit(题目提交)】的数据库操作Service
* @createDate 2024-11-16 09:35:05
*/
public interface IQuestionSubmitService extends IService<QuestionSubmit> {

    R addSubmit(QuestionSubmitAddDto dto);
}
