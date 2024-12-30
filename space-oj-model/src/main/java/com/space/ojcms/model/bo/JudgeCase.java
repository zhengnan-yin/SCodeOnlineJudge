package com.space.ojcms.model.bo;

import lombok.Data;

import java.io.Serializable;

/**
 * 测试用例
 *
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/16 9:52
 */
@Data
public class JudgeCase  implements Serializable {
    private String input;
    private String output;
}
