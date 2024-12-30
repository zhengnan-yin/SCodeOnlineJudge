package com.space.ojcms.cms.strategy.aduit;

import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.common.CommonAuditDto;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:28
 */
public interface AuditStrategy {
    R auditOperation(CommonAuditDto dto);
}
