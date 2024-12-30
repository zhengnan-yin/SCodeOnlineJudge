package com.space.ojcms.logservice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.space.ojcms.model.dto.log.SysLogQueryDto;
import com.space.ojcms.model.entity.SysOperLog;
import com.space.ojcms.logservice.mapper.SysOperLogMapper;
import com.space.ojcms.logservice.service.ISysOperLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author Administrator
* @description 针对表【sys_oper_log(操作日志表)】的数据库操作Service实现
* @createDate 2024-11-25 14:15:57
*/
@Service
public class SysOperLogServiceImpl extends ServiceImpl<SysOperLogMapper, SysOperLog>
    implements ISysOperLogService {

    @Resource
    SysOperLogMapper sysOperLogMapper;

    @Override
    public List<SysOperLog> listLog(SysLogQueryDto dto) {
        return sysOperLogMapper.listLog(dto);
    }

}




