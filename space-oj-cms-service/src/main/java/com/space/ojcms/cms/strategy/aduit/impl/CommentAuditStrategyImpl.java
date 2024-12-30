package com.space.ojcms.cms.strategy.aduit.impl;

import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import com.space.ojcms.cms.strategy.aduit.AuditStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:32
 */
@Service
public class CommentAuditStrategyImpl implements AuditStrategy {
    @Override
    @Transactional
    public R auditOperation(CommonAuditDto dto) {
        return R.ok("审核评论成功");
    }
}
