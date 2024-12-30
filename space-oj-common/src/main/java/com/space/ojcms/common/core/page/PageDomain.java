package com.space.ojcms.common.core.page;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/5 14:07
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageDomain {
    private Integer pageNum;
    private Integer pageSize;
}
