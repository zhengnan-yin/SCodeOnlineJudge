package com.space.ojcms.cms.controller;

import com.space.ojcms.common.annotations.Auth;
import com.space.ojcms.common.annotations.Log;
import com.space.ojcms.common.controller.BaseController;
import com.space.ojcms.common.core.page.PageDataInfo;
import com.space.ojcms.common.enums.BusinessType;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.article.ArticleAddDto;
import com.space.ojcms.model.dto.article.ArticleDelDto;
import com.space.ojcms.model.dto.article.ArticleQueryDto;
import com.space.ojcms.model.dto.article.ArticleUpdateDto;
import com.space.ojcms.model.dto.common.CommonAuditDto;
import com.space.ojcms.model.vo.article.ArticleDetailVo;
import com.space.ojcms.cms.service.IArticleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/8 11:20
 */
@RestController
@RequestMapping("/article")
public class ArticleController extends BaseController {
    @Resource
    IArticleService articleService;

    @PostMapping("/add")
    public R add(@RequestBody ArticleAddDto dto) {
        return articleService.save(dto);
    }

    @PostMapping("/delBatch")
    @Log(title = "删除文章", businessType = BusinessType.DELETE)
    public R delBatch(@RequestBody ArticleDelDto dto) {
        return articleService.removeBatchByIds(dto);
    }

    @PostMapping("/update")
    @Log(title = "修改文章", businessType = BusinessType.UPDATE)
    public R update(@RequestBody ArticleUpdateDto dto) {
        return articleService.update(dto);
    }

    @GetMapping("/detail/{id}")
    public R detail(@PathVariable Long id) {
        return articleService.detail(id);
    }

    @GetMapping("/list")
    public PageDataInfo list(ArticleQueryDto dto) {
        startPage();
        List<ArticleDetailVo> list = articleService.listArticle(dto);
        return getPageData(list);
    }

    @PostMapping("/audit")
    public R audit(@RequestBody CommonAuditDto dto) {
        return articleService.audit(dto);
    }

    @GetMapping("/adminArticle")
    @Auth
    public PageDataInfo adminArticle() {
        startPage();
        List<ArticleDetailVo> list = articleService.adminArticle();
        return getPageData(list);
    }
}
