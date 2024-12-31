package com.space.ojcms.logservice.aspect;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.space.ojcms.common.annotations.Log;
import com.space.ojcms.common.manage.AsyncManager;
import com.space.ojcms.common.utils.IpUtils;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.logservice.service.ISysOperLogService;
import com.space.ojcms.model.entity.SysOperLog;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;


/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/10 15:56
 */
@Aspect
@Component
@Order(2)
public class LogAspect {
    /* 1.前置通知 */
    /* 2.后置通知 */
    /* 4.返回通知 */
    /* 5.异常通知 */
    /* 3.环绕通知 */
    @Resource
    ISysOperLogService logService;

    @Resource
    AsyncManager asyncManager;

    /**
     * 记录日志-正常情况
     * JoinPoint 连接点（目标方法）
     */
    @AfterReturning(pointcut = "@annotation(log)", returning = "returnResult")
    public void doAfterReturning(JoinPoint point, Log log, Object returnResult) {
        handleLog(log, point, returnResult, null);
    }

    /**
     * 记录日志-异常情况
     */
    @AfterThrowing(pointcut = "@annotation(log)", throwing = "e")
    public void doAfterThrowing(JoinPoint point, Log log, Exception e) {
        handleLog(log, point, null, e);
    }

    /**
     * 记录日志
     */
    public void handleLog(Log log, JoinPoint point, Object returnResult, Exception e) {
        /* 获取日志参数 */
        /* 模块标题 */
        String title = log.title();
        /* 业务类型 */
        Integer businessType = log.businessType().ordinal();
        /* 包名类名 + 方法名 */
        String method = point.getTarget().getClass().getName() + "." + point.getSignature().getName() + "()";
        /* 请求方式 */
        String requestMethod = ServletUtils.getRequest().getMethod();
        /* 操作人 */
        String operName = ServletUtils.getLoginUser().getUsername();
        /* 主机IP */
        String operIp = IpUtils.getIpAddr(ServletUtils.getRequest());
        /* 请求路径 */
        String operUrl = ServletUtils.getRequest().getRequestURI();
        /* 请求参数 */
        String operParam = JSONUtil.toJsonStr(point.getArgs());
        /* 返回参数 */
        String jsonResult = null;
        if (ObjectUtil.isNotNull(returnResult)) {
            jsonResult = JSONUtil.toJsonStr(returnResult);
        }
        /* 正常或异常 */
        int status = e == null ? 0 : 1;
        /* 错误信息 */
        String errorMsg = null;
        if (ObjectUtil.isNotNull(e)) {
            errorMsg = StrUtil.sub(e.getMessage(), 0, 2000);
        }
        /* 封装数据 */
        SysOperLog sysOperLog = SysOperLog.builder()
                .title(title)
                .businessType(businessType)
                .method(method)
                .requestMethod(requestMethod)
                .operName(operName)
                .operIp(operIp)
                .operUrl(operUrl)
                .operParam(operParam)
                .jsonResult(jsonResult)
                .status(status)
                .errorMsg(errorMsg)
                .build();
        /* 异步插入日志 */
        asyncManager.executeImmediate(() -> {
            logService.save(sysOperLog);
        });
    }
}
