package com.space.ojcms.common.utils;

import com.github.pagehelper.PageHelper;
import com.space.ojcms.common.core.page.PageDomain;
import com.space.ojcms.common.core.page.PageSupport;


/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/5 14:04
 */
public class PageUtils {
    public static void startPage() {
        PageDomain pageDomain = PageSupport.pageSupport();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        /* setReasonable 开启分页参数合理化，pageNum<=0 默认查询第一页，如果 pageNum 大于实际最大页码 默认查询最后一页 */
        PageHelper.startPage(pageNum, pageSize).setReasonable(true);
    }
}
