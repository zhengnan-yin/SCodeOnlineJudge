package com.space.ojcms.question.judge.codesandbox;

import com.space.ojcms.question.judge.codesandbox.impl.DemoCodeSandBox;
import com.space.ojcms.question.judge.codesandbox.impl.RemoteCodeSandBox;
import com.space.ojcms.question.judge.codesandbox.impl.ThirdPartyCodeSandBox;

/**
 * 代码沙箱工厂
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 16:37
 */
public class CodeSandBoxFactory {
    public static ICodeSandBox newInstance(String codeType) {
        switch (codeType) {
            case "Remote":
                return new RemoteCodeSandBox();
            case "ThirdParty":
                return new ThirdPartyCodeSandBox();
            default:
                return new DemoCodeSandBox();
        }
    }
}
