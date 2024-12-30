package com.space.ojcms.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.space.ojcms.model.dto.user.UserQueryDto;
import com.space.ojcms.model.entity.SysUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2024-10-09 15:10:16
* @Entity generator.domain.SysUser
*/
public interface SysUserMapper extends BaseMapper<SysUser> {

    List<SysUser> listFrontUser(@Param("dto") UserQueryDto pageDto);
}




