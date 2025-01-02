package com.space.ojcms.question.controller;

import com.space.ojcms.common.controller.BaseController;
import com.space.ojcms.common.core.page.PageDataInfo;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.question.QuestionAddDto;
import com.space.ojcms.model.dto.question.QuestionQueryDto;
import com.space.ojcms.model.entity.Question;
import com.space.ojcms.question.service.IQuestionService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/16 9:45
 */
@RestController
@RequestMapping("/lib")
public class QuestionController extends BaseController {
    @Resource
    IQuestionService questionService;

    @PostMapping("/add")
    public R add(@RequestBody QuestionAddDto dto) {
        return questionService.addQuestion(dto);
    }

    @GetMapping("/list")
    public PageDataInfo list(QuestionQueryDto dto) {
        startPage();
        List<Question> list = questionService.listQuestion(dto);
        return getPageData(list);
    }

    @GetMapping("/detail/{id}")
    public R detail(@PathVariable Long id) {
        return R.ok(questionService.getById(id));
    }

    @GetMapping("/star/{id}")
    public R star(@PathVariable Long id) {
        return questionService.star(id);
    }

    @GetMapping("/starTop")
    public R starTop(@RequestParam(value = "top", defaultValue = "5") int top) {
        return questionService.starTop(top);
    }
}
