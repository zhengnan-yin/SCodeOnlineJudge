package com.space.ojcms.question.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2025/1/3 14:05
 */
@Slf4j
@Configuration
public class RabbitConfig implements RabbitTemplate.ConfirmCallback, RabbitTemplate.ReturnsCallback {

    @Resource
    private RabbitTemplate rabbitTemplate;

    /**
     *  PostConstruct注解是init方法，会自动调用
     *  使用前提条件：
     *      不能有返回值
     *      不能有参数
     *      不能是static的
     */
    @PostConstruct
    public void initRabbitTemplate() {
        rabbitTemplate.setConfirmCallback(this);
        rabbitTemplate.setReturnsCallback(this);
    }

    /**
     * 消息发送到交换机成功或失败时调用的方法
     * @param correlationData 消息相关信息,一般为 null
     * @param ack   发送成功 true 或失败 false
     * @param cause 失败时的原因信息，失败才会有原因
     */
    @Override
    public void confirm(CorrelationData correlationData, boolean ack, String cause) {
        log.info("CorrelationData： {}", correlationData);
        log.info("ack： {}", ack);
        log.info("cause： {}", cause);
    }

    /**
     * 消息发送到队列失败时调用的方法，只有失败才会调用
     * @param returnedMessage
     */
    @Override
    public void returnedMessage(ReturnedMessage returnedMessage) {
        log.info("消息主体： {}", returnedMessage.getMessage().getBody());
        log.info("应答码： {}", returnedMessage.getReplyCode());
        log.info("描述信息： {}", returnedMessage.getReplyText());
        log.info("使用的交换机： {}", returnedMessage.getExchange());
        log.info("使用的路由键： {}", returnedMessage.getRoutingKey());
    }
}
