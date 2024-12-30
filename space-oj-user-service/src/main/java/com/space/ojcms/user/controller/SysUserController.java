package com.space.ojcms.user.controller;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.read.listener.PageReadListener;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.space.ojcms.common.annotations.Auth;
import com.space.ojcms.common.controller.BaseController;
import com.space.ojcms.common.core.excel.UserExcel;
import com.space.ojcms.common.core.page.PageDataInfo;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.user.*;
import com.space.ojcms.model.entity.SysUser;
import com.space.ojcms.user.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 14:21
 */
@RestController
@RequestMapping("/op")
public class SysUserController extends BaseController {
    @Resource
    ISysUserService sysUserService;

    @PostMapping("/register")
    public R register(@RequestBody UserRegisterDto dto) {
        return sysUserService.save(dto);
    }

    @PostMapping("/delBatch")
    @Auth
    public R delBatch(@RequestBody UserDelDto dto) {
        return sysUserService.removeBatch(dto);
    }

    @PostMapping("/update")
    public R update(@RequestBody UserUpdateDto dto) {
        return sysUserService.update(dto);
    }

    @PostMapping("/updatePass")
    public R updatePass(@RequestBody UserPassDto dto) {
        return sysUserService.updatePass(dto);
    }

    @GetMapping("/detail/{id}")
    public R detail(@PathVariable Long id) {
        return sysUserService.detail(id);
    }

    @GetMapping("/listAdmin")
    public R listAdmin() {
        return sysUserService.listAdmin();
    }

    @GetMapping("/list")
    public PageDataInfo list(UserQueryDto pageDto) {
        startPage();
        List<SysUser> list = sysUserService.listFrontUser(pageDto);
        return getPageData(list);
    }

    @PostMapping("/enable")
    @Auth(role = {"admin"})
    public R enable(@RequestBody UserEnableDto dto) {
        return sysUserService.userEnable(dto.getUserId(), dto.getStatus());
    }

    /**
     * MultipartFile 专门用来接收 Content-Type: multipart/form-data
     *
     * @param file
     * @return
     */
    @PostMapping("/import")
    @Auth(role = {"admin"})
    public R importData(@RequestParam("file") MultipartFile file) {
        /* 解析文件插入数据库 */
        int[] count = {0};
        try {
            EasyExcel.read(file.getInputStream(), UserExcel.class, new PageReadListener<UserExcel>(dataList -> {
                dataList.stream().forEach(item -> {
                    /* 密码加密 */
                    item.setPassword(BCrypt.hashpw(item.getPassword()));
                    /* 校验同名 */
                    SysUser result = sysUserService.getOne(
                            Wrappers.lambdaQuery(SysUser.class)
                                    .eq(SysUser::getUsername, item.getUsername())
                    );
                    if (ObjectUtil.isNull(result)) {
                        SysUser sysUser = new SysUser();
                        BeanUtils.copyProperties(item, sysUser);
                        boolean flag = sysUserService.save(sysUser);
                        if (flag) {
                            count[0]++;
                        }
                    }
                });
            })).sheet().doRead();
        } catch (IOException e) {
            throw new ServiceException("读取文件失败");
        }
        return R.ok().put("success_num", count[0]);
    }

    @GetMapping("/export")
    @Auth(role = {"admin"})
    public void exportData(UserQueryDto pageDto) {
        try {
            HttpServletResponse response = ServletUtils.getResponse();
            if (ObjectUtil.isNotNull(response)) {
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                response.setCharacterEncoding("utf-8");
                /* 这里URLEncoder.encode可以防止中文乱码 当然和easyexcel没有关系 */
                String fileName = URLEncoder.encode("用户数据", "UTF-8").replaceAll("\\+", "%20");
                response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
                /* 查询数据 */
                List<SysUser> users = sysUserService.listFrontUser(pageDto);
                List<UserExcel> list = Convert.toList(UserExcel.class, users);
                EasyExcel.write(response.getOutputStream(), UserExcel.class).sheet("sheet").doWrite(list);
            }
        } catch (IOException e) {
            throw new ServiceException("导出文件异常");
        }
    }

    @GetMapping("/sign")
    public R sign() {
        return sysUserService.sign();
    }
}
