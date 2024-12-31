package com.space.ojcms.publicservice.service;

import com.space.ojcms.model.R;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 16:02
 */
public interface IStatisticAnalysis {
    R simpleAnalysis();

    R tendencyAnalysis();

    R weekHotDataAnalysis();

    R proportionAnalysis();
}
