package com.space.ojcms.model.vo.tag;

import com.space.ojcms.model.entity.Tag;
import lombok.Data;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/28 11:16
 */
@Data
public class TagListVo extends Tag {
    private List<TagListVo> children;
    private Boolean isEdit = false;
}
