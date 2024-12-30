package com.space.ojcms.common.core.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.space.ojcms.common.utils.excel.UserExcelSexConverter;
import lombok.Data;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/6 9:30
 */
@Data
public class UserExcel {
    @ExcelProperty("账号")
    private String username;
    @ExcelProperty("昵称")
    private String nickname;
    @ExcelProperty("密码")
    private String password;
    @ExcelProperty("邮箱")
    private String email;
    @ExcelProperty("电话")
    private String mobile;
    @ExcelProperty(value = "性别", converter = UserExcelSexConverter.class)
    private String sex;
    @ExcelProperty("头像")
    private String avatar;
    @ExcelProperty("备注")
    private String remark;
}
