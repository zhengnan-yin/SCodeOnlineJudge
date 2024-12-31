package com.space.ojcms.publicservice.controller;

import cn.hutool.core.util.ObjectUtil;
import com.space.ojcms.common.config.SpaceConfig;
import com.space.ojcms.common.utils.FileUploadUtils;
import com.space.ojcms.model.R;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/6 14:57
 */
@RestController
@RequestMapping("/common")
public class CommonController {
    @PostMapping("/upload")
    public R upload(@RequestParam("file") MultipartFile file) {
        if (ObjectUtil.isNull(file)) {
            return R.fail("无效参数");
        }
        /* 获取保存路径 */
        String uploadPath = SpaceConfig.getUploadPath();
        /* 保存并返回文件映射路径 */
        String url = FileUploadUtils.upload(uploadPath, file);
        return R.ok().put("url", url);
    }
}
