package com.space.ojcms.common.aspect;

import cn.hutool.http.HttpStatus;
import com.space.ojcms.common.annotations.Auth;
import com.space.ojcms.common.constants.CommonConstants;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.common.utils.ServletUtils;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/10 15:56
 */
@Aspect
@Component
@Order(0)
public class AuthAspect {
    /**
     * 校验用户的角色和类型
     * @param auth
     */
    @Before("@annotation(auth)")
    public void authCheck(Auth auth) {
        String[] roles = auth.role();
        List<String> roleList = Arrays.asList(roles);
        String authUserType = auth.userType();
        String role = ServletUtils.getLoginUser().getRole();
        String userType = ServletUtils.getLoginUser().getUserType();
        if (!roleList.contains(role) || !authUserType.equals(userType)) {
            /* 前置通知执行完会自动进入切点方法，如果不想进入，需要手动抛出异常，return 不起作用 */
            /* 抛出异常后，全局异常处理类 GlobalExceptionHandler 会检测到异常对象，完成响应 */
            throw new ServiceException(HttpStatus.HTTP_FORBIDDEN, CommonConstants.PERMISSION_NOT_ALLOW);
        }
    }
}
