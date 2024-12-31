package com.space.ojcms.question.judge.codesandbox.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.question.judge.codesandbox.ICodeSandBox;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeRequest;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 16:34
 */

@Slf4j
public class RemoteCodeSandBox implements ICodeSandBox {

    public static final String innerKey = "INNER-KEY";

    public static final String innerValue = "OJ-SERVER";

    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        /* 调用 沙箱服务 接口 */
        log.info("调用远程沙箱服务");
        HttpResponse response = HttpUtil.createPost("http://localhost:9091/codeSandBox/run")
                /* 携带 json 参数 */
                .body(JSONUtil.toJsonStr(request))
                /* 请求头中携带【内部参数】 */
                .header(innerKey, innerValue)
                /* 发送请求 */
                .execute();
        if (ObjectUtil.isNull(response) || ObjectUtil.isNull(response.body())) {
            throw new ServiceException("调用远程沙箱失败");
        }
        String data = response.body();
        return JSONUtil.toBean(data, ExecuteCodeResponse.class);
    }
}
