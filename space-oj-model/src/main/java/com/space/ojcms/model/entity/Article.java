package com.space.ojcms.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 文章表
 * @TableName article
 */
@TableName(value ="article")
@Data
public class Article extends BaseEntity implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long articleId;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 文章内容
     */
    private String content;

    /**
     * 文章封面
     */
    private String picture;

    /**
     * 浏览量
     */
    private Long viewsNum;

    /**
     * 点赞量
     */
    private Long thumbNum;

    /**
     * 状态 0=待审核 1=通过 2=拒绝
     */
    private Integer status;

    /**
     * 发布状态 0=草稿 1=已发布 2=回收站
     */
    private Integer isPublish;

    /**
     * 状态 0=删除 1=正常
     */
    private Integer delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
