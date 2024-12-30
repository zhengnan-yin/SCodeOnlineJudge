package com.space.ojcms.model.dto.user;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/4 16:38
 */
@Data
public class UserQueryDto {
    private String keyWord;
    private String email;
    private String mobile;
    private String sex;
    private Integer status;
    private String startTime;
    private String endTime;
}
