package com.space.ojcms.model.bo;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/16 9:52
 */
@Data
public class JudgeConfig implements Serializable {
    private int timeLimit;
    private int memoryLimit;
    private int stackHeapLimit;
}
