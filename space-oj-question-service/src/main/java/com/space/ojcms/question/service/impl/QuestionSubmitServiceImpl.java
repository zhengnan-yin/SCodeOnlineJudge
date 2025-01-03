package com.space.ojcms.question.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.space.ojcms.common.manage.AsyncManager;
import com.space.ojcms.common.utils.ServletUtils;
import com.space.ojcms.feignclientserivce.IJudgeServiceFeign;
import com.space.ojcms.model.R;
import com.space.ojcms.model.dto.submit.QuestionSubmitAddDto;
import com.space.ojcms.model.entity.Question;
import com.space.ojcms.model.entity.QuestionSubmit;
import com.space.ojcms.question.constants.MqConstants;
import com.space.ojcms.question.mapper.QuestionSubmitMapper;
import com.space.ojcms.question.service.IQuestionService;
import com.space.ojcms.question.service.IQuestionSubmitService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author Administrator
* @description 针对表【question_submit(题目提交)】的数据库操作Service实现
* @createDate 2024-11-16 09:35:05
*/
@Service
public class QuestionSubmitServiceImpl extends ServiceImpl<QuestionSubmitMapper, QuestionSubmit>
    implements IQuestionSubmitService {

    @Resource
    IQuestionService questionService;

    @Resource
    @Lazy
    IJudgeServiceFeign judgeServiceFeign;

    @Resource
    AsyncManager asyncManager;

    @Resource
    RabbitTemplate rabbitTemplate;

    @Override
    public R addSubmit(QuestionSubmitAddDto dto) {
        if (StrUtil.isBlank(dto.getCode())) {
            return R.fail("代码不能为空");
        }
        if (StrUtil.isBlank(dto.getLanguage())) {
            dto.setLanguage("java");
        }
        Question question = questionService.getById(dto.getQuestionId());
        if (ObjectUtil.isNull(question)) {
            return R.fail("题目不存在");
        }
        QuestionSubmit questionSubmit = new QuestionSubmit();
        BeanUtils.copyProperties(dto, questionSubmit);
        questionSubmit.setCreateBy(ServletUtils.getLoginUser().getUsername());
        boolean flag = save(questionSubmit);
        /* TODO 题目答题次数 + 1 */
        /* 异步判题 */
        /*asyncManager.executeDelay(() -> {
            judgeServiceFeign.doJudge(questionSubmit.getSubmitId());
        });*/
        /* 消息队列代替以前的异步 */
        rabbitTemplate.convertAndSend(MqConstants.EXCHANGE_JUDGE,MqConstants.ROUTING_KEY_JUDGE,questionSubmit.getSubmitId());
        return flag ? R.ok() : R.fail();
    }
}




