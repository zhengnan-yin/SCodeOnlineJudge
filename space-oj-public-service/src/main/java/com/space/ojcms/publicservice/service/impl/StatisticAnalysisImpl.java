package com.space.ojcms.publicservice.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.space.ojcms.common.enums.AuditStatusEnums;
import com.space.ojcms.common.enums.DelFlagEnums;
import com.space.ojcms.common.enums.IsPublishEnums;
import com.space.ojcms.model.R;
import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.vo.analysis.ProportionAnalysisVo;
import com.space.ojcms.model.vo.analysis.SimpleAnalysisVo;
import com.space.ojcms.model.vo.analysis.TendencyAnalysisVo;
import com.space.ojcms.publicservice.mapper.StatisticAnalysisMapper;
import com.space.ojcms.publicservice.service.IStatisticAnalysis;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 16:02
 */
@Service
public class StatisticAnalysisImpl implements IStatisticAnalysis {
    @Resource
    ArticleMapper articleMapper;
    @Resource
    ITagService tagService;
    @Resource
    StatisticAnalysisMapper statisticAnalysisMapper;
    @Override
    public R simpleAnalysis() {
        /* 查询已发布且通过审核的文章数量 */
        Long totalArticle = articleMapper.selectCount(
                Wrappers.lambdaQuery(Article.class)
                        .eq(Article::getIsPublish, IsPublishEnums.PUBLISHED.getCode())
                        .eq(Article::getStatus, AuditStatusEnums.SUCCESS.getCode())
                        .eq(Article::getDelFlag, DelFlagEnums.NORMAL.getCode())
        );
        /* 查询标签总数 */
        Long totalTag = tagService.count();
        /* 查询当天文章数量 */
        Long dayUpArticle = articleMapper.selectCount(
                Wrappers.lambdaQuery(Article.class)
                        .eq(Article::getIsPublish, IsPublishEnums.PUBLISHED.getCode())
                        .eq(Article::getStatus, AuditStatusEnums.SUCCESS.getCode())
                        .eq(Article::getDelFlag, DelFlagEnums.NORMAL.getCode())
                        .between(Article::getCreateTime, LocalDate.now(), LocalDate.now().plusDays(1))
        );
        /* 查询昨日文章数量 */
        Long yesterdayArticle = articleMapper.selectCount(
                Wrappers.lambdaQuery(Article.class)
                        .eq(Article::getIsPublish, IsPublishEnums.PUBLISHED.getCode())
                        .eq(Article::getStatus, AuditStatusEnums.SUCCESS.getCode())
                        .eq(Article::getDelFlag, DelFlagEnums.NORMAL.getCode())
                        .between(Article::getCreateTime, LocalDate.now().plusDays(-1), LocalDate.now())
        );
        /* 计算日增长 */
        BigDecimal tempNum1 = new BigDecimal((dayUpArticle - yesterdayArticle) * 1.0 + "");
        BigDecimal tempNum2 = new BigDecimal(yesterdayArticle + "");
        BigDecimal divide = null;
        BigDecimal dayUpArticlePercent = null;
        try {
            divide = tempNum1.divide(tempNum2);
            dayUpArticlePercent = divide.multiply(new BigDecimal("100"));
        } catch (Exception e) {
            /* 分母为 0 */
            dayUpArticlePercent = new BigDecimal(dayUpArticle + "").multiply(new BigDecimal("100"));
        }
        /* 数据封装 */
        SimpleAnalysisVo analysisVo = new SimpleAnalysisVo();
        analysisVo.setTotalArticle(totalArticle);
        analysisVo.setTotalTag(totalTag);
        analysisVo.setDayUpArticle(dayUpArticle);
        analysisVo.setDayUpArticlePercent(dayUpArticlePercent);
        return R.ok(analysisVo);
    }

    @Override
    public R tendencyAnalysis() {
        List<TendencyAnalysisVo> list = statisticAnalysisMapper.tendencyAnalysis();
        return R.ok(list);
    }

    @Override
    public R weekHotDataAnalysis() {
        List<Article> list = statisticAnalysisMapper.weekHotDataAnalysis();
        return R.ok(list);
    }

    @Override
    public R proportionAnalysis() {
        List<ProportionAnalysisVo> list = statisticAnalysisMapper.proportionAnalysis();
        return R.ok(list);
    }
}
