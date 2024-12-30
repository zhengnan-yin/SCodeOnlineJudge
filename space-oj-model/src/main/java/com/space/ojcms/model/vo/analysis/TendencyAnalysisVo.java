package com.space.ojcms.model.vo.analysis;

import lombok.Data;

import java.time.LocalDate;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/14 16:11
 */
@Data
public class TendencyAnalysisVo {
    private LocalDate date;
    private Long counts;
}
