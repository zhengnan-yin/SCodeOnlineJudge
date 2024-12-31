package com.space.ojcms.question.controller.feign;

import com.space.ojcms.feignclientserivce.IQuestionServiceFeign;
import com.space.ojcms.model.entity.Question;
import com.space.ojcms.model.entity.QuestionSubmit;
import com.space.ojcms.question.service.IQuestionService;
import com.space.ojcms.question.service.IQuestionSubmitService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/31 11:22
 */
@RestController
@RequestMapping("/feign")
public class QuestionFeignController implements IQuestionServiceFeign {

    @Resource
    IQuestionService questionService;
    @Resource
    IQuestionSubmitService questionSubmitService;

    @GetMapping("/submitDetail")
    @Override
    public QuestionSubmit getQuestionSubmitById(long questionSubmitId) {
        return questionSubmitService.getById(questionSubmitId);
    }
    @GetMapping("/questionDetail")
    @Override
    public Question getQuestionById(Long questionId) {
        return questionService.getById(questionId);
    }
    @PostMapping("/updateSubmit")
    @Override
    public boolean updateQuestionSubmitById(QuestionSubmit updateSubmit) {
        return questionSubmitService.updateById(updateSubmit);
    }
}
