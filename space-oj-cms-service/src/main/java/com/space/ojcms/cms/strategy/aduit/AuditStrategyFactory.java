package com.space.ojcms.cms.strategy.aduit;

import com.space.ojcms.common.utils.SpringUtils;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:53
 */
public class AuditStrategyFactory {
    public static AuditStrategy getAuditStrategy(int type) {
        if (type == 0) {
            return SpringUtils.getBean("articleAuditStrategyImpl");
        } else if(type == 1) {
            return SpringUtils.getBean("commentAuditStrategyImpl");
        }
        return null;
    }
}
