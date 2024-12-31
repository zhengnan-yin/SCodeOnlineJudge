package com.space.ojcms.question.controller;

import com.space.ojcms.common.controller.BaseController;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.submit.QuestionSubmitAddDto;
import com.space.ojcms.question.service.IQuestionSubmitService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;


/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 11:09
 */
@RestController
@RequestMapping("/submit")
public class QuestionSubmitController extends BaseController {
    @Resource
    IQuestionSubmitService questionSubmitService;
    @PostMapping("/add")
    public R add(@RequestBody QuestionSubmitAddDto dto) {
        return R.ok(questionSubmitService.addSubmit(dto));
    }
}
