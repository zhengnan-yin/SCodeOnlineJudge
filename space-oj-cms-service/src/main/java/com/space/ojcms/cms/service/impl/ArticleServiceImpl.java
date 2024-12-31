package com.space.ojcms.cms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.space.ojcms.cms.service.ITagService;
import com.space.ojcms.common.constants.ArticleConstants;
import com.space.ojcms.common.constants.AuditConstants;
import com.space.ojcms.common.enums.*;
import com.space.ojcms.common.manage.AsyncManager;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.article.ArticleAddDto;
import com.space.ojcms.model.dto.article.ArticleDelDto;
import com.space.ojcms.model.dto.article.ArticleQueryDto;
import com.space.ojcms.model.dto.article.ArticleUpdateDto;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.entity.ArticleTag;
import com.space.ojcms.model.entity.SysUser;
import com.space.ojcms.model.entity.Tag;
import com.space.ojcms.model.vo.article.ArticleDetailVo;
import com.space.ojcms.cms.mapper.ArticleMapper;
import com.space.ojcms.cms.mapper.ArticleTagMapper;
import com.space.ojcms.cms.mapper.TagMapper;
import com.space.ojcms.cms.service.IArticleService;
import com.space.ojcms.cms.strategy.aduit.AuditStrategy;
import com.space.ojcms.cms.strategy.aduit.AuditStrategyContext;
import com.space.ojcms.cms.strategy.aduit.AuditStrategyFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/8 11:25
 */
@Service
@Slf4j
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements IArticleService {
    // private Log log = LogFactory.getLog(ArticleServiceImpl.class);

    @Resource
    ArticleMapper articleMapper;
    @Resource
    TagMapper tagMapper;
    @Resource
    ArticleTagMapper articleTagMapper;
    @Resource
    AutoAuditService autoAuditService;
    @Resource
    AsyncManager asyncManager;

    @Resource
    ITagService tagService;

    @Override
    @Transactional
    public R save(ArticleAddDto dto) {
        if (StrUtil.isBlank(dto.getTitle())) {
            return R.fail(ArticleConstants.ARTICLE_TITLE_EMPTY);
        }
        if (StrUtil.isBlank(dto.getContent())) {
            return R.fail(ArticleConstants.ARTICLE_CONTENT_EMPTY);
        }
        /* 发布文章，需要标签参数校验 */
        if (ObjectUtil.isNotNull(dto.getIsPublish()) && dto.getIsPublish().equals(IsPublishEnums.PUBLISHED.getCode())) {
            if (CollUtil.isEmpty(dto.getTagIds())) {
                return R.fail(ArticleConstants.ARTICLE_TAG_EMPTY);
            }
        }
        Article article = new Article();
        BeanUtils.copyProperties(dto, article);
        article.setCreateBy(ServletUtils.getLoginUser().getUsername());
        int count = articleMapper.insert(article);
        if (count == 0) {
            return R.fail();
        }
        // 插入文章-标签相关信息
        List<Long> tagIds = dto.getTagIds();
        if (CollUtil.isNotEmpty(tagIds)) {
            for (Long tagId : tagIds) {
                Tag tag = tagMapper.selectById(tagId);
                if (ObjectUtil.isNotNull(tag)) {
                    ArticleTag articleTag = new ArticleTag();
                    articleTag.setArticleId(article.getArticleId());
                    articleTag.setTagId(tagId);
                    articleTagMapper.insert(articleTag);
                }
            }
        }
        /* 如果是发布，需要开启一个 【自动审核】的线程 */
        if (ObjectUtil.isNotNull(dto.getIsPublish()) && dto.getIsPublish().equals(IsPublishEnums.PUBLISHED.getCode())) {
            /* 异步审核 */
            asyncManager.executeImmediate(() -> {
                autoAuditService.autoAudit(dto, article.getArticleId());
            });
        }
        return R.ok();
    }


    @Override
    @Transactional
    public R removeBatchByIds(ArticleDelDto dto) {
        List<Long> ids = dto.getIds();
        if (CollUtil.isNotEmpty(ids)) {
            for (Long id : ids) {
                articleMapper.update(
                        Wrappers.lambdaUpdate(Article.class)
                                .eq(Article::getArticleId, id)
                                .set(Article::getUpdateBy, ServletUtils.getLoginUser().getUsername())
                                .set(Article::getDelFlag, DelFlagEnums.DELETE.getCode())
                );
            }
        }
        return R.ok();
    }

    @Override
    @Transactional
    public R update(ArticleUpdateDto dto) {
        if (StrUtil.isBlank(dto.getTitle())) {
            return R.fail(ArticleConstants.ARTICLE_TITLE_EMPTY);
        }
        if (StrUtil.isBlank(dto.getContent())) {
            return R.fail(ArticleConstants.ARTICLE_CONTENT_EMPTY);
        }
        if (CollUtil.isEmpty(dto.getTagIds())) {
            return R.fail(ArticleConstants.ARTICLE_TAG_EMPTY);
        }
        Long articleId = dto.getArticleId();
        Article result = articleMapper.selectById(articleId);
        if (ObjectUtil.isNull(result)) {
            return R.fail(ArticleConstants.ARTICLE_NOT_EXISTS);
        }
        Article article = new Article();
        BeanUtils.copyProperties(dto, article);
        article.setUpdateBy(ServletUtils.getLoginUser().getUsername());
        int count = articleMapper.updateById(article);
        if (count == 0) {
            return R.fail();
        }
        // 删除原有的文章-标签相关信息
        articleTagMapper.delete(
                Wrappers.lambdaUpdate(ArticleTag.class)
                        .eq(ArticleTag::getArticleId, dto.getArticleId())
        );
        List<Long> tagIds = dto.getTagIds();
        // 插入文章-标签相关信息
        for (Long tagId : tagIds) {
            Tag tag = tagMapper.selectById(tagId);
            if (ObjectUtil.isNotNull(tag)) {
                ArticleTag articleTag = new ArticleTag();
                articleTag.setArticleId(article.getArticleId());
                articleTag.setTagId(tagId);
                articleTagMapper.insert(articleTag);
            }
        }
        /* TODO 如果是发布，需要开启一个 【自动审核】的线程 */
        return R.ok();
    }

    @Override
    public R detail(Long id) {
        /* 验证文章是否存在 */
        ArticleDetailVo detail = articleMapper.selectDetail(id);
        if (ObjectUtil.isNull(detail)) {
            return R.fail(ArticleConstants.ARTICLE_NOT_EXISTS);
        }
        Integer status = detail.getStatus();
        /* 前台用户不可访问待审核或审核拒绝的文章 */
        if (!status.equals(1)) {
            SysUser loginUser = ServletUtils.getLoginUser();
            if (UserTypeEnums.USER_TYPE_FRONT.getCode().equals(loginUser.getUserType())) {
                return R.fail(ArticleConstants.ARTICLE_NOT_VISIBLE);
            }
        }
        /* 浏览量更新 */
        articleMapper.update(
                Wrappers.lambdaUpdate(Article.class)
                        .eq(Article::getArticleId, id)
                        .set(Article::getViewsNum, detail.getViewsNum() + 1)
        );
        return R.ok(detail);
    }

    @Override
    public List<ArticleDetailVo> listArticle(ArticleQueryDto dto) {
        Integer code = dto.getCode();
        if (!ArticleStatusEnums.checkArticleStatus(code)) {
            return new ArrayList<>();
        }
        if (dto.getCode().equals(5)) {
            dto.setCreateBy(ServletUtils.getLoginUser().getUsername());
        }
        return articleMapper.selectArticleList(dto);
    }

    @Override
    public R audit(CommonAuditDto dto) {
        Integer type = dto.getType();
        if (ObjectUtil.isNull(type) || !CommonAuditEnums.checkAudit(type)) {
            return R.fail(AuditConstants.ERROR_AUDIT_TYPE);
        }
        AuditStrategy strategy = AuditStrategyFactory.getAuditStrategy(type);
        /* 审核 */
        AuditStrategyContext context = new AuditStrategyContext(strategy);
        return context.audit(dto);
    }

    @Override
    public List<ArticleDetailVo> adminArticle() {
        return articleMapper.selectAdminArticle();
    }


    @Override
    public Long selectPublishedArticleCounts() {
        return articleMapper.selectCount(
                Wrappers.lambdaQuery(Article.class)
                        .eq(Article::getIsPublish, IsPublishEnums.PUBLISHED.getCode())
                        .eq(Article::getStatus, AuditStatusEnums.SUCCESS.getCode())
                        .eq(Article::getDelFlag, DelFlagEnums.NORMAL.getCode())
        );
    }

    @Override
    public Long selectTagTotalCounts() {
        return tagService.count();
    }

    @Override
    public Long selectTodayArticleCounts() {
        return articleMapper.selectCount(
                Wrappers.lambdaQuery(Article.class)
                        .eq(Article::getIsPublish, IsPublishEnums.PUBLISHED.getCode())
                        .eq(Article::getStatus, AuditStatusEnums.SUCCESS.getCode())
                        .eq(Article::getDelFlag, DelFlagEnums.NORMAL.getCode())
                        .between(Article::getCreateTime, LocalDate.now(), LocalDate.now().plusDays(1))
        );
    }

    @Override
    public Long selectYesterdayArticleCounts() {
        return articleMapper.selectCount(
                Wrappers.lambdaQuery(Article.class)
                        .eq(Article::getIsPublish, IsPublishEnums.PUBLISHED.getCode())
                        .eq(Article::getStatus, AuditStatusEnums.SUCCESS.getCode())
                        .eq(Article::getDelFlag, DelFlagEnums.NORMAL.getCode())
                        .between(Article::getCreateTime, LocalDate.now().plusDays(-1), LocalDate.now())
        );
    }
}
