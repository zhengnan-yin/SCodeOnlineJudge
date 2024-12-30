package com.space.ojcms.cms.strategy.aduit.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.entity.AuditInfo;
import com.space.ojcms.cms.mapper.ArticleMapper;
import com.space.ojcms.cms.mapper.AuditInfoMapper;
import com.space.ojcms.cms.strategy.aduit.AuditStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:32
 */
@Service
public class ArticleAuditStrategyImpl implements AuditStrategy {
    @Resource
    ArticleMapper articleMapper;
    @Resource
    AuditInfoMapper auditInfoMapper;
    @Override
    @Transactional
    public R auditOperation(CommonAuditDto dto) {
        Article article = articleMapper.selectById(dto.getRefId());
        if (ObjectUtil.isNull(article)) {
            return R.fail("没有找到文章");
        }
        /* 审核 */
        articleMapper.update(
                Wrappers.lambdaUpdate(Article.class)
                        .eq(Article::getArticleId, dto.getRefId())
                        .set(Article::getStatus, dto.getStatus())
        );
        /* 插入审核信息 */
        AuditInfo auditInfo = new AuditInfo();
        auditInfo.setType(dto.getType());
        auditInfo.setRefId(dto.getRefId());
        auditInfo.setStatus(dto.getStatus());
        auditInfo.setMessage(dto.getMessage());
        auditInfo.setRemark(dto.getRemark());
        auditInfoMapper.insert(auditInfo);
        return R.ok();
    }
}
