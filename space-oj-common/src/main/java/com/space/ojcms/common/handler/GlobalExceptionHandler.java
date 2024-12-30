package com.space.ojcms.common.handler;

import cn.hutool.core.util.ObjectUtil;
import com.space.ojcms.common.exceptions.FileExtensionException;
import com.space.ojcms.common.exceptions.FileSizeLimitException;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.model.R;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理类，专门对项目中抛出的某些指定异常做响应处理，防止出现500的情况
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/10 16:22
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FileSizeLimitException.class)
    public R handleFileSizeLimitException(FileSizeLimitException e) {
        return R.fail(e.getMessage());
    }
    @ExceptionHandler(FileExtensionException.class)
    public R handleFileExtensionException(FileExtensionException e) {
        return R.fail(e.getMessage());
    }

    @ExceptionHandler(ServiceException.class)
    public R handleServiceException(ServiceException e) {
        Integer code = e.getCode();
        return ObjectUtil.isNotNull(code) ? R.fail(code, e.getMsg()) : R.fail(e.getMsg());
    }
}
