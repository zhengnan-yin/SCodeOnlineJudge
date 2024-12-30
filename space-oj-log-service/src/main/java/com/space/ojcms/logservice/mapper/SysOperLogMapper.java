package com.space.ojcms.logservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.space.ojcms.model.dto.log.SysLogQueryDto;
import com.space.ojcms.model.entity.SysOperLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【sys_oper_log(操作日志表)】的数据库操作Mapper
* @createDate 2024-11-25 14:15:57
* @Entity com.space.ojcms.model.entity.SysOperLog
*/
public interface SysOperLogMapper extends BaseMapper<SysOperLog> {

    List<SysOperLog> listLog(@Param("dto") SysLogQueryDto dto);
}




