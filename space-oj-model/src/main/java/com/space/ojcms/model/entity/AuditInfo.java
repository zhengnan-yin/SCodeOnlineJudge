package com.space.ojcms.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 审核信息表
 * @TableName audit_info
 */
@TableName(value ="audit_info")
@Data
public class AuditInfo extends BaseEntity implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long auditInfoId;

    /**
     * 审核对象类型，0=文章 1=评论
     */
    private Integer type;

    /**
     * 被审核对象 id
     */
    private Long refId;

    /**
     * 状态 0=待审核 1=通过 2=拒绝
     */
    private Integer status;

    /**
     * 审核消息
     */
    private String message;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
