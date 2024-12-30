package com.space.ojcms.model.vo.analysis;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 16:11
 */
@Data
public class SimpleAnalysisVo {
    private Long totalArticle;
    private Long totalTag;
    private Long dayUpArticle;
    private BigDecimal dayUpArticlePercent;
}
