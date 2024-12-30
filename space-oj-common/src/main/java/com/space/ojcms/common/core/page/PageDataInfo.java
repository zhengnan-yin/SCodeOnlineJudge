package com.space.ojcms.common.core.page;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/5 11:45
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageDataInfo {
    private Integer code;
    private String msg;
    private Long total;
    private List<?> rows;
}
