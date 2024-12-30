package com.space.ojcms.cms.strategy.aduit;

import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:48
 */
@AllArgsConstructor
@NoArgsConstructor
public class AuditStrategyContext {
    private AuditStrategy auditStrategy;
    public R audit(CommonAuditDto dto) {
        return auditStrategy.auditOperation(dto);
    }
}
