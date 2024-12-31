package com.space.ojcms.feignclientserivce;

import com.space.ojcms.model.entity.Question;
import com.space.ojcms.model.entity.QuestionSubmit;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/31 10:07
 */
@FeignClient(name = "space-oj-question-service", path = "/api/question/feign")
public interface IQuestionServiceFeign {
    @GetMapping("/submitDetail")
    QuestionSubmit getQuestionSubmitById(@RequestParam("questionSubmitId") long questionSubmitId);

    @GetMapping("/questionDetail")
    Question getQuestionById(@RequestParam("questionId") Long questionId);

    @PostMapping("/updateSubmit")
    boolean updateQuestionSubmitById(@RequestBody QuestionSubmit updateSubmit);
}
