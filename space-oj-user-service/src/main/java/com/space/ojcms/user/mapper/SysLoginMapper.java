package com.space.ojcms.user.mapper;

import com.space.ojcms.model.LoginUser;
import org.apache.ibatis.annotations.Param;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 10:33
 */
public interface SysLoginMapper {
    LoginUser loadUserByUsername(@Param("username") String username,@Param("userType") String userType);
}
