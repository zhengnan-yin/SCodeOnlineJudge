package com.space.ojcms.user.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.constants.CommonConstants;
import com.space.ojcms.common.constants.LoginConstants;
import com.space.ojcms.common.constants.UserConstants;
import com.space.ojcms.common.enums.DelFlagEnums;
import com.space.ojcms.common.enums.EnableEnums;
import com.space.ojcms.common.enums.UserTypeEnums;
import com.space.ojcms.common.utils.CommonUtils;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.model.LoginUser;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.user.*;
import com.space.ojcms.model.entity.SysUser;
import com.space.ojcms.user.mapper.SysUserMapper;
import com.space.ojcms.user.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 14:27
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {
    @Resource
    SysUserMapper sysUserMapper;

    @Resource
    RedisUtils redisUtils;

    @Override
    public R save(UserRegisterDto dto) {
        if (StrUtil.isBlank(dto.getUsername()) || StrUtil.isBlank(dto.getPassword())) {
            return R.fail(UserConstants.INVALID_ACCOUNT_PASSWORD);
        }
        // 同名校验
        SysUser user = sysUserMapper.selectOne(
                Wrappers.lambdaQuery(SysUser.class)
                        .eq(SysUser::getUsername, dto.getUsername())
        );
        if (ObjectUtil.isNotNull(user)) {
            return R.fail(UserConstants.ACCOUNT_NAME_EXISTS);
        }
        // Md5(相同的密码，密文相同，一般需要加"盐")
        // dto.setPassword(SecureUtil.md5(dto.getUsername() + dto.getPassword()));
        // BCrypt(相同的密码，密文不同)
        user = new SysUser();
        BeanUtils.copyProperties(dto, user);
        user.setPassword(BCrypt.hashpw(dto.getPassword()));
        int counts = sysUserMapper.insert(user);
        if (counts == 0) {
            return R.fail();
        }
        return R.ok();
    }

    @Override
    @Transactional
    public R removeBatch(UserDelDto dto) {
        List<Long> ids = dto.getIds();
        if (CollUtil.isEmpty(ids)) {
            return R.fail(UserConstants.INVALID_IDS);
        }
        for (Long id : ids) {
            if (!id.equals(ServletUtils.getLoginUser().getUserId())) {
                SysUser user = new SysUser();
                user.setUserId(id);
                user.setDelFlag(DelFlagEnums.DELETE.getCode());
                user.setUpdateBy(ServletUtils.getLoginUser().getUsername());
                sysUserMapper.updateById(user);
            }
        }
        return R.ok();
    }

    @Override
    public R update(UserUpdateDto dto) {
        SysUser user = sysUserMapper.selectById(dto.getUserId());
        if (ObjectUtil.isNull(user)) {
            return R.fail(UserConstants.ACCOUNT_NOT_EXISTS);
        }
        if (StrUtil.isBlank(dto.getNickname()) || dto.getNickname().length() < 2) {
            return R.fail(UserConstants.NICKNAME_ERROR);
        }
        if (StrUtil.isBlank(dto.getEmail()) || !CommonUtils.getEmailPattern().matcher(dto.getEmail()).matches()) {
            return R.fail(UserConstants.EMAIL_ERROR);
        }
        if (!ServletUtils.isAdmin() && !ServletUtils.getLoginUser().getUserId().equals(dto.getUserId())) {
            return R.fail(CommonConstants.PERMISSION_NOT_ALLOW);
        }
        dto.setUpdateBy(ServletUtils.getLoginUser().getUsername());
        SysUser params = new SysUser();
        BeanUtils.copyProperties(dto, params);
        int count = sysUserMapper.updateById(params);
        if (count == 0) {
            return R.fail();
        }
        /* 更新的如果是登录者自己的信息，session 中的对象需要同步 */
        if (dto.getUserId().equals(ServletUtils.getLoginUser().getUserId())) {
            SysUser sysUser = ServletUtils.getLoginUser();
            LoginUser loginUser = new LoginUser();
            BeanUtils.copyProperties(sysUser, loginUser);
            BeanUtils.copyProperties(dto, sysUser);
            loginUser.setUser(sysUser);
            ServletUtils.getSession().setAttribute(LoginConstants.USER_LOGIN_KEY, loginUser);
        }
        return R.ok();
    }

    @Override
    public R detail(Long id) {
        SysUser sysUser = sysUserMapper.selectById(id);
        return R.ok(sysUser);
    }

    @Override
    public R updatePass(UserPassDto dto) {
        Long userId = ServletUtils.getLoginUser().getUserId();
        SysUser result = sysUserMapper.selectById(userId);
        if (!BCrypt.checkpw(dto.getPassword(), result.getPassword())) {
            return R.fail(UserConstants.OLD_PASS_ERROR);
        }
        int count = sysUserMapper.update(
                Wrappers.lambdaUpdate(SysUser.class)
                        .eq(SysUser::getUserId, userId)
                        .set(SysUser::getPassword, BCrypt.hashpw(dto.getNewPassword()))
        );
        return count == 0 ? R.fail() : R.ok();
    }

    @Override
    public R listAdmin() {
        List<SysUser> sysUsers = sysUserMapper.selectList(
                Wrappers.lambdaQuery(SysUser.class)
                        .eq(SysUser::getUserType, UserTypeEnums.USER_TYPE_BACKED.getCode())
                        .orderByAsc(SysUser::getUserId)
        );
        return R.ok(sysUsers);
    }

    @Override
    public List<SysUser> listFrontUser(UserQueryDto pageDto) {
        return sysUserMapper.listFrontUser(pageDto);
    }

    @Override
    public R userEnable(Long userId, Integer status) {
        if (ServletUtils.getLoginUser().getUserId().equals(userId)) {
            return R.fail(UserConstants.USER_ID_ERROR);
        }
        if (!EnableEnums.checkCode(status)) {
            return R.fail(UserConstants.USER_STATUS_ERROR);
        }
        SysUser user = sysUserMapper.selectById(userId);
        int count = 0;
        if (ObjectUtil.isNotNull(user)) {
            count = sysUserMapper.update(
                    Wrappers.lambdaUpdate(SysUser.class)
                            .eq(SysUser::getUserId, userId)
                            .set(SysUser::getStatus, status)
            );
        }
        return count == 0 ? R.fail() : R.ok();
    }

    @Override
    public R sign() {
        /* 获取当前日期年月日 */
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        int dayOfMonth = now.getDayOfMonth();
        /* 将 sign_record:年份月份:登录者ID 的 value 进行修改，将日期对应的 0 修改成 1 */
        Long userId = ServletUtils.getLoginUser().getUserId();
        String key = StrUtil.format("{}{}{}:{}", CommonCacheConstants.USER_SIGN_PREFIX, year, month, userId);
        redisUtils.setBitMap(key, dayOfMonth, true);
        return R.ok();
    }

}
