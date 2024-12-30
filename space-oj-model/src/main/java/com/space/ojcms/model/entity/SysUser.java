package com.space.ojcms.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @TableName sys_user
 */
@TableName(value ="sys_user")
@Data
public class SysUser extends BaseEntity implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long userId;

    /**
     * 用户账号
     */
    private String username;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 用户电话
     */
    private String mobile;

    /**
     * 性别 0=男 1=女
     */
    private String sex;

    /**
     * 用户头像
     */
    private String avatar;

    /**
     * 用户状态 0=停用 1=正常
     */
    private Integer status;

    /**
     * 角色 common=普通用户 admin=管理员
     */
    private String role;

    /**
     * 用户类型 00=后台用户 01=前台用户
     */
    private String userType;

    /**
     * 状态 0=删除 1=正常
     */
    private Integer delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}