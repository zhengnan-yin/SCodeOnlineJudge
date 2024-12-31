package com.space.ojcms.feignclientserivce;

import com.space.ojcms.model.entity.QuestionSubmit;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/31 10:08
 */
@FeignClient(name = "space-oj-judge-service", path = "/api/judge/feign")
public interface IJudgeServiceFeign {
    @GetMapping("/doJudge")
    QuestionSubmit doJudge(@RequestParam("submitId") Long submitId);
}
