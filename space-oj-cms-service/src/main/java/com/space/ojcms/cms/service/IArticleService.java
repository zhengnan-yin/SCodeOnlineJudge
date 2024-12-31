package com.space.ojcms.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.article.ArticleAddDto;
import com.space.ojcms.model.dto.article.ArticleDelDto;
import com.space.ojcms.model.dto.article.ArticleQueryDto;
import com.space.ojcms.model.dto.article.ArticleUpdateDto;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.vo.article.ArticleDetailVo;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/8 11:25
 */
public interface IArticleService extends IService<Article> {

    R save(ArticleAddDto dto);

    R removeBatchByIds(ArticleDelDto dto);

    R update(ArticleUpdateDto dto);

    R detail(Long id);

    List<ArticleDetailVo> listArticle(ArticleQueryDto dto);

    R audit(CommonAuditDto dto);

    List<ArticleDetailVo> adminArticle();


    /* Feign */
    Long selectPublishedArticleCounts();

    Long selectTagTotalCounts();

    Long selectTodayArticleCounts();

    Long selectYesterdayArticleCounts();
}
