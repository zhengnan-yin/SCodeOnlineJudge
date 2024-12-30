package com.space.ojcms.common.exceptions;

import org.apache.tomcat.util.http.fileupload.FileUploadException;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/7 11:45
 */
public class FileSizeLimitException extends FileUploadException {
    public FileSizeLimitException(long maxSize) {
        super("文件最大限制（MB）：" + maxSize / 1024 / 1024);
    }
}
