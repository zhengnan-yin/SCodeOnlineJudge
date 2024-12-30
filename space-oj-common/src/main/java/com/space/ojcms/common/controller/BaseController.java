package com.space.ojcms.common.controller;

import com.github.pagehelper.PageInfo;
import com.space.ojcms.common.core.page.PageDataInfo;
import com.space.ojcms.common.utils.PageUtils;

import java.util.List;

/**
 * 基础 Controller 提供分页的前置准备、数据封装
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/5 11:39
 */
public class BaseController {
    public void startPage() {
        PageUtils.startPage();
    }

    /**
     * 将查询数据封装成 PageDataInfo
     * @param list
     * @return
     */
    public PageDataInfo getPageData(List<?> list) {
        PageDataInfo pageDataInfo = new PageDataInfo();
        pageDataInfo.setCode(0);
        pageDataInfo.setMsg("查询成功");
        pageDataInfo.setRows(list);
        Long total = new PageInfo<>(list).getTotal();
        pageDataInfo.setTotal(total);
        return pageDataInfo;
    }
}
