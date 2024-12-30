package com.space.ojcms.common.constants;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/29 11:29
 */
public interface TagConstants {
    String INVALID_TAG_NAME = "无效标签名称";
    String INVALID_PARENT_ID = "无效parentId参数";
    Integer LEVEL = 4;
    String MAX_LEVEL = "标签最多"+ LEVEL + "级, 请仔细检查";
    String INVALID_IDS = "无效ids参数";
    String TAG_CHILD_ERROR = "要删除的标签下有子标签信息，请仔细检查";
    String TAG_NOT_EXISTS = "没有找到标签";
    String INVALID_STATUS = "无效status参数";
}
