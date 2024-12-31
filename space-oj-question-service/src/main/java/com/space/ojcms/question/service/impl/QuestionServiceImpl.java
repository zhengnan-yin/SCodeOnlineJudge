package com.space.ojcms.question.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.question.QuestionAddDto;
import com.space.ojcms.model.dto.question.QuestionQueryDto;
import com.space.ojcms.model.entity.Question;
import com.space.ojcms.question.mapper.QuestionMapper;
import com.space.ojcms.question.service.IQuestionService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @author Administrator
 * @description 针对表【question(题目信息表)】的数据库操作Service实现
 * @createDate 2024-11-16 09:35:05
 */
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question>
        implements IQuestionService {

    @Resource
    QuestionMapper questionMapper;

    @Resource
    RedisUtils redisUtils;

    @Override
    public R addQuestion(QuestionAddDto dto) {
        /* 必要的参数校验 */
        if (StrUtil.isBlank(dto.getTitle()) || StrUtil.isBlank(dto.getContent())) {
            return R.fail("题目标题和内容不能为空");
        }
        if (CollUtil.isEmpty(dto.getTags())) {
            return R.fail("标签不能为空");
        }
        if (CollUtil.isEmpty(dto.getJudgeCase())) {
            return R.fail("测试用例至少一组");
        }
        Question question = new Question();
        BeanUtils.copyProperties(dto, question);
        question.setCreateBy(ServletUtils.getLoginUser().getUsername());
        boolean flag = save(question);
        return flag ? R.ok() : R.fail();
    }

    @Override
    public List<Question> listQuestion(QuestionQueryDto dto) {
        return questionMapper.selectQuestionList(dto);
    }

    @Override
    public R star(Long id) {
        Question question = questionMapper.selectById(id);
        if (ObjectUtil.isNull(question)) {
            return R.fail("题目不存在");
        }
        Long userId = ServletUtils.getLoginUser().getUserId();
        /* 判断用户是否收藏 */
        List<Long> questionIds = redisUtils.rangeListAll(CommonCacheConstants.USER_STAR_LIST_QUESTION + userId);
        if (CollUtil.isNotEmpty(questionIds) && questionIds.contains(id)) {
            return R.ok("已经收藏过了");
        }
        /* TODO 数据库更新 - 但项目中采取了定时任务，只是为了演示定时任务 */
        /* 用户收藏 */
        redisUtils.lpush(CommonCacheConstants.USER_STAR_LIST_QUESTION + userId, id);
        /* 题目收藏数量 + 1 */
        redisUtils.zSetIncr(CommonCacheConstants.STAR_LIST_QUESTION, id);
        return R.ok();
    }

    @Override
    public R starTop(int top) {
        if (top > 0 && top < 11) {
            Set<Long> questionIds = redisUtils.zSetOrderByDesc(CommonCacheConstants.STAR_LIST_QUESTION, 0, top - 1);
            List<Question> questions = new ArrayList<>();
            if (CollUtil.isNotEmpty(questionIds)) {
                /* 查询题目信息 */
                questions = listByIds(questionIds);
            }
            return R.ok(questions);
        }
        return R.fail();
    }
}




