package com.space.ojcms.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.space.ojcms.model.entity.Tag;
import com.space.ojcms.model.vo.tag.TagListVo;

import java.util.List;

/**
* @author Administrator
* @description 针对表【tag(标签表)】的数据库操作Mapper
* @createDate 2024-10-09 15:10:16
* @Entity generator.domain.Tag
*/
public interface TagMapper extends BaseMapper<Tag> {

    List<TagListVo> treeList(Long parentId);
}




