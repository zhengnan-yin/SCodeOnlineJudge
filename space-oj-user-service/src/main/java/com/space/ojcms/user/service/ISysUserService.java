package com.space.ojcms.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.user.*;
import com.space.ojcms.model.entity.SysUser;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 14:26
 */
public interface ISysUserService extends IService<SysUser> {
    R save(UserRegisterDto dto);

    R removeBatch(UserDelDto dto);

    R update(UserUpdateDto dto);

    R detail(Long id);

    R updatePass(UserPassDto dto);

    R listAdmin();

    List<SysUser> listFrontUser(UserQueryDto pageDto);

    R userEnable(Long userId, Integer status);

    R sign();
}
