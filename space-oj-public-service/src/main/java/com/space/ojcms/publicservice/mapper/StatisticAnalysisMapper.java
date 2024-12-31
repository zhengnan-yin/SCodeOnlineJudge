package com.space.ojcms.publicservice.mapper;


import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.vo.analysis.ProportionAnalysisVo;
import com.space.ojcms.model.vo.analysis.TendencyAnalysisVo;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/15 10:26
 */
public interface StatisticAnalysisMapper {
    List<TendencyAnalysisVo> tendencyAnalysis();

    List<Article> weekHotDataAnalysis();

    List<ProportionAnalysisVo> proportionAnalysis();
}
