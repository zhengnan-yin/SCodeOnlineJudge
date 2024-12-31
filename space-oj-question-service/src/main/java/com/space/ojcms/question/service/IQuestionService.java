package com.space.ojcms.question.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.question.QuestionAddDto;
import com.space.ojcms.model.dto.question.QuestionQueryDto;
import com.space.ojcms.model.entity.Question;

import java.util.List;

/**
* @author Administrator
* @description 针对表【question(题目信息表)】的数据库操作Service
* @createDate 2024-11-16 09:35:05
*/
public interface IQuestionService extends IService<Question> {

    R addQuestion(QuestionAddDto dto);

    List<Question> listQuestion(QuestionQueryDto dto);

    R star(Long id);

    R starTop(int top);
}
