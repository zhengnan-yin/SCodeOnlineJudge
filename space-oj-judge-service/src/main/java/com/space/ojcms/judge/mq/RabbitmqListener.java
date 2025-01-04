package com.space.ojcms.judge.mq;

import com.rabbitmq.client.Channel;
import com.space.ojcms.judge.constants.MqConstants;
import com.space.ojcms.judge.service.IJudgeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;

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
    public void processMessage(Long questionSubmitId, Message message, Channel channel) {
        long deliveryTag = message.getMessageProperties().getDeliveryTag();
        try {
            log.info("判题服务接收到判题请求，需要判题ID： {}", questionSubmitId);
            judgeService.doJudge(questionSubmitId);
            channel.basicAck(deliveryTag, false);
        } catch (IOException e) {
            /* 返回 nack 信息 */
            /* 获取消息是否是重复投递的 */
            Boolean redelivered = message.getMessageProperties().getRedelivered();

            /* 第三个参数表示是否将消息重新放回队列： true表示重新放回 false表示丢弃 */
            try {
                if (redelivered) {
                    /* 重复投递后续策略 */
                    channel.basicNack(deliveryTag, false, true);
                } else {
                    /* 不是重复投递后续策略 */
                    channel.basicNack(deliveryTag, false, false);
                    // channel.basicReject(deliveryTag, false);
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            throw new RuntimeException(e);
        }
    }
}
