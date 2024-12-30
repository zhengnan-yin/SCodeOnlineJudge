package com.space.ojcms.logservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.space.ojcms.model.dto.log.SysLogQueryDto;
import com.space.ojcms.model.entity.SysOperLog;

import java.util.List;

/**
* @author Administrator
* @description 针对表【sys_oper_log(操作日志表)】的数据库操作Service
* @createDate 2024-11-25 14:15:57
*/
public interface ISysOperLogService extends IService<SysOperLog> {

    List<SysOperLog> listLog(SysLogQueryDto dto);
}
