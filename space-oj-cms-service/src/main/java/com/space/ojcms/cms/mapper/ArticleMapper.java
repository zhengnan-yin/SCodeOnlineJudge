package com.space.ojcms.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.space.ojcms.model.dto.article.ArticleQueryDto;
import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.vo.article.ArticleDetailVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【article(文章表)】的数据库操作Mapper
* @createDate 2024-10-09 15:10:16
* @Entity generator.domain.Article
*/
public interface ArticleMapper extends BaseMapper<Article> {

    ArticleDetailVo selectDetail(Long id);

    List<ArticleDetailVo> selectArticleList(@Param("dto") ArticleQueryDto dto);

    List<ArticleDetailVo> selectAdminArticle();
}




