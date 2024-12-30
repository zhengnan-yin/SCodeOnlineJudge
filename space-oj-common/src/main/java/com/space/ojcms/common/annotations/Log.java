package com.space.ojcms.common.annotations;

import com.space.ojcms.common.enums.BusinessType;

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
public @interface Log {
    String title() default "";
    BusinessType businessType() default BusinessType.OTHER;
}
