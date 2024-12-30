package com.space.ojcms.model.dto.user;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 9:36
 */
@Data
public class UserUpdateDto {
    private Long userId;
    private String nickname;
    private String email;
    private String mobile;
    private String sex;
    private String avatar;
    private Integer status;
    private String role;
    private String updateBy;
    private String remark;
    private Integer delFlag;
}
