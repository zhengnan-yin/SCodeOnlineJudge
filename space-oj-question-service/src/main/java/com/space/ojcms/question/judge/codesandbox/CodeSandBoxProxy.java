package com.space.ojcms.question.judge.codesandbox;

import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeRequest;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/30 9:08
 */
@Slf4j
@AllArgsConstructor
public class CodeSandBoxProxy implements ICodeSandBox{
    /* 被代理的沙箱 */
    private ICodeSandBox codeSandBox;
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        log.info("代码沙箱接收参数：{}", request);
        ExecuteCodeResponse response = codeSandBox.executeCode(request);
        log.info("代码沙箱响应参数：{}", response);
        return response;
    }
}
