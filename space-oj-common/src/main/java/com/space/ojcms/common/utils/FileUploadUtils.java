package com.space.ojcms.common.utils;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.file.FileNameUtil;
import cn.hutool.core.util.IdUtil;
import com.space.ojcms.common.config.SpaceConfig;
import com.space.ojcms.common.constants.CommonConstants;
import com.space.ojcms.common.exceptions.FileExtensionException;
import com.space.ojcms.common.exceptions.FileSizeLimitException;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/7 9:43
 */
public class FileUploadUtils {
    /* 允许的文件格式 */
    private static final String[] FILE_EXTENSION = {"png", "jpg", "jpeg", "gif", "xlsx", "xls"};

    public static final long DEFAULT_MAX_SIZE = 10 * 1024 * 1024;

    /**
     * 将文件保存至指定目录
     * @param baseDir
     * @param file
     * @return
     */
    public static String upload(String baseDir, MultipartFile file) {
        try {
            /* 校验文件扩展名 */
            checkFileExtension(file);
            /* 校验文件大小 */
            checkFileSize(file);
            /* 文件重命名 */
            String fileName = IdUtil.simpleUUID() + file.getOriginalFilename();
            /* 获取上传路径 */
            String filePath = getAbsoluteFilePath(baseDir, fileName);
            /* 保存文件 */
            FileUtil.writeFromStream(file.getInputStream(), filePath);
            /* 返回文件上传路径 */
            return getPathFileName(filePath);
        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void checkFileSize(MultipartFile file) throws FileSizeLimitException {
        long size = file.getSize();
        if(size > DEFAULT_MAX_SIZE) {
            throw new FileSizeLimitException(DEFAULT_MAX_SIZE);
        }
    }

    private static void checkFileExtension(MultipartFile file) throws FileExtensionException {
        /* 获取文件名称 */
        String filename = file.getOriginalFilename();
        /* 获取文件扩展名 */
        String extension = FileNameUtil.extName(filename);
        /* 获取程序允许的文件扩展名 */
        List<String> suffixList = Arrays.asList(FILE_EXTENSION);
        if (!suffixList.contains(extension)) {
            throw new FileExtensionException(FILE_EXTENSION, extension, filename);
        }
    }

    private static String getAbsoluteFilePath(String baseDir, String fileName) {
        if (!FileUtil.exist(baseDir)) {
            FileUtil.mkdir(baseDir);
        }
        return baseDir + File.separator + fileName;
    }

    private static String getPathFileName(String filePath) {
        int lastIndex = SpaceConfig.getProfile().length() + 1;
        return File.separator + CommonConstants.FILE_PROFILE + File.separator + filePath.substring(lastIndex);
    }
}
