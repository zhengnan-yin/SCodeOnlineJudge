package com.space.ojcms.cms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.constants.TagConstants;
import com.space.ojcms.common.enums.EnableEnums;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.tag.TagAddDto;
import com.space.ojcms.model.dto.tag.TagDelDto;
import com.space.ojcms.model.dto.tag.TagUpdateDto;
import com.space.ojcms.model.entity.Tag;
import com.space.ojcms.model.vo.tag.TagListVo;
import com.space.ojcms.cms.mapper.TagMapper;
import com.space.ojcms.cms.service.ITagService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/27 10:27
 */
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements ITagService {
    @Resource
    TagMapper tagMapper;

    @Resource
    RedisUtils redisUtils;

    @Override
    @Transactional
    public R save(TagAddDto dto) {
        // 数据校验
        if (StrUtil.isBlank(dto.getTagName())) {
            return R.fail(TagConstants.INVALID_TAG_NAME);
        }
        Long parentId = dto.getParentId();
        Tag parent = null;
        if (ObjectUtil.isNotNull(parentId) && parentId != 0) {
            parent = tagMapper.selectById(dto.getParentId());
            if (ObjectUtil.isNull(parent)) {
                return R.fail(TagConstants.INVALID_PARENT_ID);
            }
            // 校验添加的层级,最多四级
            String ancestors = parent.getAncestors();
            if (StrUtil.isNotBlank(ancestors)) {
                String[] arr = ancestors.split(",");
                if (arr.length >= TagConstants.LEVEL) {
                    return R.fail(TagConstants.MAX_LEVEL);
                }
            }
        } else {
            parentId = 0L;
            dto.setParentId(parentId);
        }
        Tag tag = new Tag();
        BeanUtils.copyProperties(dto, tag);
        tag.setCreateBy(ServletUtils.getLoginUser().getUsername());
        int counts = tagMapper.insert(tag);
        // 更新祖级祖级列表
        if (ObjectUtil.isNotNull(parent)) {
            String ancestors = parent.getAncestors();
            String params = null;
            if (StrUtil.isBlank(ancestors)) {
                params = parent.getTagId() + "," + tag.getTagId();
            } else {
                params = ancestors + "," + tag.getTagId();
            }
            // 封装数据
            Tag wrapper = new Tag();
            wrapper.setTagId(tag.getTagId());
            wrapper.setAncestors(params);
            // 修改
            tagMapper.updateById(wrapper);
        }
        if (counts == 0) {
            return R.fail();
        }
        /* 删除缓存 */
        redisUtils.delCacheObject(CommonCacheConstants.ARTICLE_TAGS);
        return R.ok();
    }

    @Override
    @Transactional
    public R removeBatch(TagDelDto dto) {
        List<Long> ids = dto.getIds();
        if (CollUtil.isEmpty(ids)) {
            return R.fail(TagConstants.INVALID_IDS);
        }
        List<Tag> tag = tagMapper.selectList(
                Wrappers.lambdaQuery(Tag.class)
                        .in(Tag::getParentId, ids)
        );
        if (CollUtil.isEmpty(tag)) {
            removeBatchByIds(ids);
            /* 删除缓存 */
            redisUtils.delCacheObject(CommonCacheConstants.ARTICLE_TAGS);
            return R.ok();
        }
        return R.fail(TagConstants.TAG_CHILD_ERROR);
    }

    @Override
    public R update(TagUpdateDto dto) {
        Tag tag = tagMapper.selectById(dto.getTagId());
        if (ObjectUtil.isNull(tag)) {
            return R.fail(TagConstants.TAG_NOT_EXISTS);
        }
        if (tag.getTagId().equals(dto.getParentId())) {
            return R.fail(TagConstants.INVALID_PARENT_ID);
        }
        if (StrUtil.isBlank(dto.getTagName())) {
            return R.fail(TagConstants.INVALID_TAG_NAME);
        }
        if (ObjectUtil.isNotNull(dto.getStatus())) {
            if (!EnableEnums.checkCode(dto.getStatus())) {
                return R.fail(TagConstants.INVALID_STATUS);
            }
        }
        Long parentId = dto.getParentId();
        Tag parent = null;
        if (ObjectUtil.isNotNull(parentId) && parentId != 0) {
            parent = tagMapper.selectById(dto.getParentId());
            if (ObjectUtil.isNull(parent)) {
                return R.fail(TagConstants.INVALID_PARENT_ID);
            }
            // 校验添加的层级,最多四级
            String ancestors = parent.getAncestors();
            if (StrUtil.isNotBlank(ancestors)) {
                String[] arr = ancestors.split(",");
                if (arr.length >= TagConstants.LEVEL) {
                    return R.fail(TagConstants.MAX_LEVEL);
                }
            }
        }
        // 更新祖级祖级列表
        Tag wrapper = new Tag();
        if (ObjectUtil.isNotNull(parent)) {
            String ancestors = parent.getAncestors();
            String params = null;
            if (StrUtil.isBlank(ancestors)) {
                params = parent.getTagId() + "," + dto.getTagId();
            } else {
                params = ancestors + "," + dto.getTagId();
            }
            // 封装数据
            wrapper.setAncestors(params);
        }
        wrapper.setTagId(dto.getTagId());
        wrapper.setParentId(parentId);
        wrapper.setTagName(dto.getTagName());
        wrapper.setStatus(dto.getStatus());
        wrapper.setRemark(dto.getRemark());
        wrapper.setUpdateBy(ServletUtils.getLoginUser().getUsername());
        // 修改
        tagMapper.updateById(wrapper);
        /* 删除缓存 */
        redisUtils.delCacheObject(CommonCacheConstants.ARTICLE_TAGS);
        return R.ok();
    }

    @Override
    public R getById(Long id) {
        Tag tag = tagMapper.selectById(id);
        return R.ok(tag);
    }

    @Override
    public R treeList() {
        List<TagListVo> listVos = tagMapper.treeList(0L);
        return R.ok(listVos);
    }

    @Override
    public List<Tag> queryTagList() {
        List<Tag> list;
        if (redisUtils.hasKey(CommonCacheConstants.ARTICLE_TAGS)) {
            list = redisUtils.getCacheObject(CommonCacheConstants.ARTICLE_TAGS);
        } else {
            list = list(
                    Wrappers.lambdaQuery(Tag.class)
                            .eq(Tag::getStatus, EnableEnums.ENABLED.getCode())
            );
            redisUtils.setCacheObject(CommonCacheConstants.ARTICLE_TAGS, list);
        }
        return list;
    }
}
