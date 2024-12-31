package com.space.ojcms.question.judge.codesandbox.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 9:48
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JudgeInfo {
    /* 消耗时间 */
    private Long time;
    /* 消耗内存 */
    private Long memory;
    /* 程序执行信息 */
    private String executeMessage;
}
