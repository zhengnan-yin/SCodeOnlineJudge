package com.space.ojcms.cms.service.impl;

import cn.hutool.dfa.WordTree;
import com.space.ojcms.common.constants.AuditConstants;
import com.space.ojcms.common.enums.AuditStatusEnums;
import com.space.ojcms.model.dto.article.ArticleAddDto;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import com.space.ojcms.cms.strategy.aduit.AuditStrategy;
import com.space.ojcms.cms.strategy.aduit.AuditStrategyFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/15 16:23
 */
@Service
@Slf4j
public class AutoAuditService {
    private static WordTree tree = new WordTree();

    /* 静态块 - Class 被类加载器加载到内存后自动调用，且只会被调用一次，一般用来做些初始化 */
    static {
        tree.addWords("二货", "傻瓜");
    }

    /* 如果关键字比较多，建议保存到数据库表，然后在初始化方法中调用 mapper 进行查询 */
    @PostConstruct
    public void init() {
        /* 查询敏感字 */
        /* 存入 WordTree*/
    }


    /**
     * 审核流程： 校验文章的标题和内容是否包含敏感字
     *
     * @param dto
     */
    public void autoAudit(ArticleAddDto dto, Long articleId) {
        String title = dto.getTitle();
        String content = dto.getContent();
        AuditStrategy auditStrategy = AuditStrategyFactory.getAuditStrategy(0);
        CommonAuditDto commonAuditDto = new CommonAuditDto();
        commonAuditDto.setType(0);
        commonAuditDto.setRefId(articleId);
        /* 字符串 contains 效率极低！！！优化：DFA 算法 */
        if (tree.isMatch(title) || tree.isMatch(content)) {
            /* 走拒绝流程 */
            commonAuditDto.setStatus(AuditStatusEnums.REFUSE.getCode());
            commonAuditDto.setMessage(AuditConstants.ERROR_WORD);
        } else {
            /* 走通过流程 */
            commonAuditDto.setStatus(AuditStatusEnums.SUCCESS.getCode());
            commonAuditDto.setMessage(AuditConstants.AUDIT_PASS);
        }
        commonAuditDto.setRemark(AuditConstants.AUDIT_REMARK);
        auditStrategy.auditOperation(commonAuditDto);
    }
}
