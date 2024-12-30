package com.space.ojcms.common.core.page;

import cn.hutool.core.util.StrUtil;
import com.space.ojcms.common.utils.ServletUtils;

import javax.servlet.http.HttpServletRequest;

/**
 * 获取请求参数中的 pageNum pageSize 并封装成 PageDomain
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/5 14:26
 */
public class PageSupport {
    public static PageDomain pageSupport() {
        HttpServletRequest request = ServletUtils.getRequest();
        String num = request.getParameter("pageNum");
        String size = request.getParameter("pageSize");
        int pageNum = 1;
        int pageSize = 10;
        if (StrUtil.isNotBlank(num)) {
            pageNum = Integer.parseInt(num);
        }
        if (StrUtil.isNotBlank(size)) {
            pageSize = Integer.parseInt(size);
        }
        return PageDomain.builder().pageNum(pageNum).pageSize(pageSize).build();
    }
}
