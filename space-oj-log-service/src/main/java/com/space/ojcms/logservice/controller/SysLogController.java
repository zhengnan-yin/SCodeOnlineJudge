package com.space.ojcms.logservice.controller;

import com.space.ojcms.common.annotations.Auth;
import com.space.ojcms.common.controller.BaseController;
import com.space.ojcms.common.core.page.PageDataInfo;
import com.space.ojcms.logservice.service.ISysOperLogService;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.log.SysLogQueryDto;
import com.space.ojcms.model.entity.SysOperLog;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/25 16:27
 */
@RestController
@RequestMapping("/log")
public class SysLogController extends BaseController {
    @Resource
    ISysOperLogService logService;

    @GetMapping("/list")
    @Auth
    public PageDataInfo list(SysLogQueryDto dto) {
        startPage();
        List<SysOperLog> list = logService.listLog(dto);
        return getPageData(list);
    }

    @GetMapping("/detail/{id}")
    @Auth
    public R detail(@PathVariable Long id) {
        return R.ok(logService.getById(id));
    }

    @GetMapping("/del/{id}")
    @Auth
    public R del(@PathVariable Long id) {
        return R.ok(logService.removeById(id));
    }
}
