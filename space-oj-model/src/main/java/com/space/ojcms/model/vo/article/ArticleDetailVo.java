package com.space.ojcms.model.vo.article;

import com.space.ojcms.model.entity.Article;
import com.space.ojcms.model.entity.SysUser;
import com.space.ojcms.model.entity.Tag;
import lombok.Data;

import java.util.List;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/10/10 11:24
 */
@Data
public class ArticleDetailVo extends Article {
    private SysUser user;
    private List<Tag> tags;
}
