package com.space.ojcms.common.utils;

import java.util.regex.Pattern;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 9:47
 */
public class CommonUtils {
    private static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern emailPattern = Pattern.compile(EMAIL_PATTERN);

    public static Pattern getEmailPattern() {
        return emailPattern;
    }
}
