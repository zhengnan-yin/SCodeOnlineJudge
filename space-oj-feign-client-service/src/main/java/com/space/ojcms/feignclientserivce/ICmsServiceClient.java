package com.space.ojcms.feignclientserivce;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/31 10:11
 */
@FeignClient(name = "space-oj-cms-service", path = "/api/cms/feign")
public interface ICmsServiceClient {
    @GetMapping("/articleCounts")
    Long selectPublishedArticleCounts();
    @GetMapping("/tagCounts")
    Long selectTagTotalCounts();
    @GetMapping("/todayArticlesCounts")
    Long selectTodayArticleCounts();
    @GetMapping("/yesterdayArticleCounts")
    Long selectYesterdayArticleCounts();
}
