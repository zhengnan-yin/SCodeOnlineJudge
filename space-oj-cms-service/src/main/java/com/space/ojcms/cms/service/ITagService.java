package com.space.ojcms.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.tag.TagAddDto;
import com.space.ojcms.model.dto.tag.TagDelDto;
import com.space.ojcms.model.dto.tag.TagUpdateDto;
import com.space.ojcms.model.entity.Tag;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/27 10:27
 */
public interface ITagService extends IService<Tag> {
    R save(TagAddDto dto);

    R removeBatch(TagDelDto dto);

    R update(TagUpdateDto dto);

    R getById(Long id);

    R treeList();

    List<Tag> queryTagList();
}
