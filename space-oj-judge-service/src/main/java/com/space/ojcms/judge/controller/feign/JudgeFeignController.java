package com.space.ojcms.judge.controller.feign;

import com.space.ojcms.feignclientserivce.IJudgeServiceFeign;
import com.space.ojcms.judge.service.IJudgeService;
import com.space.ojcms.model.entity.QuestionSubmit;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/31 11:09
 */
@RestController
@RequestMapping("/feign")
public class JudgeFeignController implements IJudgeServiceFeign {
    @Resource
    IJudgeService judgeService;
    @GetMapping("/doJudge")
    @Override
    public QuestionSubmit doJudge(Long submitId) {
        return judgeService.doJudge(submitId);
    }
}
