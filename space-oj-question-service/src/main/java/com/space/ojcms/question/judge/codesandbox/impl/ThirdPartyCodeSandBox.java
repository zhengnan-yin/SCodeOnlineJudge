package com.space.ojcms.question.judge.codesandbox.impl;

import com.space.ojcms.question.judge.codesandbox.ICodeSandBox;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeRequest;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeResponse;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 16:34
 */
public class ThirdPartyCodeSandBox implements ICodeSandBox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        System.out.println("这是一个ThirdParty沙箱");
        return null;
    }
}
