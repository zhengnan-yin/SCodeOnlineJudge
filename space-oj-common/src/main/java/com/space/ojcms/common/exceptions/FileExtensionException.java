package com.space.ojcms.common.exceptions;

import cn.hutool.core.util.StrUtil;
import org.apache.tomcat.util.http.fileupload.FileUploadException;

import java.util.Arrays;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/7 11:21
 */
public class FileExtensionException extends FileUploadException {
    /* 允许上传的格式 */
    private String[] allowedExtension;
    /* 当前上传的格式 */
    private String extension;
    /* 文件名称 */
    private String filename;
    public FileExtensionException(String[] allowedExtension, String extension, String filename) {
        super(StrUtil.format("文件【{}】格式【{}】不正确，只允许上传【{}】", filename, extension, Arrays.toString(allowedExtension)));
        this.allowedExtension = allowedExtension;
        this.extension = extension;
        this.filename = filename;
    }
}
