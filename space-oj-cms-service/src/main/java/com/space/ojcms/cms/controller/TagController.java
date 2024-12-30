package com.space.ojcms.cms.controller;

import com.space.ojcms.common.annotations.Auth;
import com.space.ojcms.common.annotations.Idempotence;
import com.space.ojcms.common.annotations.Log;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.tag.TagAddDto;
import com.space.ojcms.model.dto.tag.TagDelDto;
import com.space.ojcms.model.dto.tag.TagUpdateDto;
import com.space.ojcms.model.entity.Tag;
import com.space.ojcms.cms.service.ITagService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/9/27 13:41
 */
@RestController
@RequestMapping("/tag")
public class TagController {
    @Resource
    ITagService tagService;

    @PostMapping("/add")
    @Auth
    @Log(title = "新增标签")
    public R add(@RequestBody TagAddDto dto) {
        return tagService.save(dto);
    }

    @PostMapping("/delBatch")
    @Auth
    @Log(title = "删除标签")
    public R delBatch(@RequestBody TagDelDto dto) {
        return tagService.removeBatch(dto);
    }

    @PostMapping("/update")
    @Auth
    @Log(title = "修改标签")
    @Idempotence
    public R update(@RequestBody TagUpdateDto dto) {
        return tagService.update(dto);
    }

    @GetMapping("/detail/{id}")
    public R detail(@PathVariable Long id) {
        return tagService.getById(id);
    }

    @GetMapping("/treeList")
    public R treeList() {
        return tagService.treeList();
    }

    @GetMapping("/list")
    public R list() {
        List<Tag> list = tagService.queryTagList();
        return R.ok(list);
    }
}
