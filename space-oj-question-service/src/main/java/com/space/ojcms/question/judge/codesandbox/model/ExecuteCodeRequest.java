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
public class ExecuteCodeRequest {
    /* 代码语言 */
    private String language;
    /* 代码 */
    private String code;
    /* 输入用例 */
    private List<String> inputList;
}
