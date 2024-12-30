package com.space.ojcms.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志表
 *
 * @TableName sys_oper_log
 */
@TableName(value = "sys_oper_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SysOperLog implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long operId;

    /**
     * 模块标题
     */
    private String title;

    /**
     * 业务类型 0其他 1新增 2修改 3删除
     */
    private Integer businessType;

    /**
     * 方法名称
     */
    private String method;

    /**
     * 请求方式
     */
    private String requestMethod;

    /**
     * 操作人
     */
    private String operName;

    /**
     * 主机ip地址
     */
    private String operIp;

    /**
     * 请求路径
     */
    private String operUrl;

    /**
     * 请求参数 json格式
     */
    private String operParam;

    /**
     * 返回参数 json格式
     */
    private String jsonResult;

    /**
     * 操作状态 0正常 1异常
     */
    private Integer status;

    /**
     * 错误消息
     */
    private String errorMsg;

    /**
     * 操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}