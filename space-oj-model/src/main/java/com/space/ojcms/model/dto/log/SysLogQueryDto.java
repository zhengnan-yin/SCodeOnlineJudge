package com.space.ojcms.model.dto.log;

import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/25 16:28
 */
@Data
public class SysLogQueryDto {
    private String keyWord;
    private String startTime;
    private String endTime;
    private String operName;
}
