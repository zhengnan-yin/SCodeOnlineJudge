package com.space.ojcms.judge.mq;

import com.space.ojcms.judge.constants.MqConstants;
import com.space.ojcms.judge.service.IJudgeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2025/1/3 11:50
 */
@Component
@Slf4j
public class RabbitmqListener {
    @Resource
    IJudgeService judgeService;
    @RabbitListener(queues = {MqConstants.QUEUE_JUDGE})
    public void processMessage(Long questionSubmitId) {
        log.info("判题服务接收到判题请求，需要判题ID： {}", questionSubmitId);
        judgeService.doJudge(questionSubmitId);
    }
}
