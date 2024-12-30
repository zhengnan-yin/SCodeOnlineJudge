package com.space.ojcms.common.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/10 15:52
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Auth {
    String userType() default "00";

    String[] role() default {"common", "admin"};
}
