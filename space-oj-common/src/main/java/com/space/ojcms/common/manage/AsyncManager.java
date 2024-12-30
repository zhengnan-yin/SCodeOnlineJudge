package com.space.ojcms.common.manage;

import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/25 11:21
 */
@Component
public class AsyncManager {

    @Resource
    ThreadPoolTaskExecutor threadPoolTaskExecutor;

    @Resource
    ScheduledExecutorService scheduledExecutorService;

    public void executeImmediate(Runnable task) {
        threadPoolTaskExecutor.submit(task);
    }

    public void executeDelay(Runnable task) {
        scheduledExecutorService.schedule(task, 10, TimeUnit.MILLISECONDS);
    }
}
