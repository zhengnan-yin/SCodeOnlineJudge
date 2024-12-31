package com.space.ojcms.question.judge.codesandbox.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 16:16
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExecuteCodeResponse {
    /* 提示信息，例如：编译失败.... */
    private String message;
    /* 沙箱执行结果 */
    private List<String> outputList;
    private JudgeInfo judgeInfo;
}
