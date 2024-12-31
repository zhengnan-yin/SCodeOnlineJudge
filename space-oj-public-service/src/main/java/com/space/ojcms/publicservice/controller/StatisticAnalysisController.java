package com.space.ojcms.publicservice.controller;

import com.space.ojcms.model.R;
import com.space.ojcms.publicservice.service.IStatisticAnalysis;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 16:02
 */
@RestController
@RequestMapping("/analysis")
public class StatisticAnalysisController {
    @Resource
    IStatisticAnalysis statisticAnalysis;

    @GetMapping("/simple")
    public R simpleAnalysis() {
        return statisticAnalysis.simpleAnalysis();
    }

    @GetMapping("/tendency")
    public R tendencyAnalysis() {
        return statisticAnalysis.tendencyAnalysis();
    }

    @GetMapping("/weekHot")
    public R weekHotDataAnalysis() {
        return statisticAnalysis.weekHotDataAnalysis();
    }

    @GetMapping("/proportion")
    public R proportionAnalysis() {
        return statisticAnalysis.proportionAnalysis();
    }
}
