package com.space.ojcms.model.dto.common;


import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 9:16
 */
@Data
public class CommonAuditDto {
    private Integer type;
    private Long refId;
    private Integer status;
    private String message;
    private String remark;
}
