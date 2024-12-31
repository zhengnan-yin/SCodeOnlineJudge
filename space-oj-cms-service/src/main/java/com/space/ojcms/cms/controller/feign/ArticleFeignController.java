package com.space.ojcms.cms.controller.feign;

import com.space.ojcms.cms.service.IArticleService;
import com.space.ojcms.feignclientserivce.ICmsServiceClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/31 10:34
 */
@RestController
@RequestMapping("/feign")
public class ArticleFeignController implements ICmsServiceClient {
    @Resource
    IArticleService articleService;

    @GetMapping("/articleCounts")
    @Override
    public Long selectPublishedArticleCounts() {
        return articleService.selectPublishedArticleCounts();
    }

    @GetMapping("/tagCounts")
    @Override
    public Long selectTagTotalCounts() {
        return articleService.selectTagTotalCounts();
    }

    @GetMapping("/todayArticlesCounts")
    @Override
    public Long selectTodayArticleCounts() {
        return articleService.selectTodayArticleCounts();
    }

    @GetMapping("/yesterdayArticleCounts")
    @Override
    public Long selectYesterdayArticleCounts() {
        return articleService.selectYesterdayArticleCounts();
    }
}
