package com.space.ojcms.common.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/11 11:33
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Idempotence {
    /* 间隔时间 */
    int time() default 10000;
    /* 提示信息 */
    String message() default "提交太频繁，请稍后提交";
}
