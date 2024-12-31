package com.space.ojcms.judge.codesandbox;

import com.space.ojcms.judge.codesandbox.model.ExecuteCodeRequest;
import com.space.ojcms.judge.codesandbox.model.ExecuteCodeResponse;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 16:15
 */
public interface ICodeSandBox {
    ExecuteCodeResponse executeCode(ExecuteCodeRequest request);
}
