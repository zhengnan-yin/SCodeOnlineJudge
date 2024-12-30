package com.space.ojcms.common.task;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.space.ojcms.common.constants.CommonCacheConstants;
import com.space.ojcms.common.utils.RedisUtils;
import com.space.ojcms.model.entity.Question;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Set;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/25 11:27
 */
@EnableScheduling
@Component
@Slf4j
public class ScheduledTask {

    @Resource
    RedisUtils redisUtils;

    @Resource
    QuestionMapper questionMapper;

    /* 支持 cron 表达式 */
    @Scheduled(fixedRate = 3600000L, initialDelay = 60000L)
    public void updateQuestionFavourNum() {
        log.info("Schedule Task Start Working");
        Set<ZSetOperations.TypedTuple> typedTuples = redisUtils.zSetWithScore(CommonCacheConstants.STAR_LIST_QUESTION);
        for (ZSetOperations.TypedTuple typedTuple : typedTuples) {
            Long questionId = (Long)typedTuple.getValue();
            Double score = typedTuple.getScore();
            questionMapper.update(
                    Wrappers.lambdaUpdate(Question.class)
                            .set(Question::getFavourNum, score)
                            .eq(Question::getQuestionId, questionId)
            );
        }
        log.info("Schedule Task Finished");
    }
}
