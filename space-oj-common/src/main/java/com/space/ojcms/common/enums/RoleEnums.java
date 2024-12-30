package com.space.ojcms.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/11 11:20
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum RoleEnums {
    ADMIN("admin", "管理员"),
    COMMON("common", "普通用户");
    private String role;
    private String desc;
}
