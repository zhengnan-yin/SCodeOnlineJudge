package com.space.ojcms.common.utils;

import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/4 15:38
 */
@Component
@SuppressWarnings("all")
public class RedisUtils {
    @Resource
    RedisTemplate redisTemplate;

    /**
     * 缓存基本数据
     *
     * @param key
     * @param value
     * @param <T>
     */
    public <T> void setCacheObject(String key, T value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 缓存基本数据，含过期时间，单位秒
     *
     * @param key
     * @param value
     * @param <T>
     */
    public <T> void setCacheObject(String key, T value, int timeout) {
        setCacheObject(key, value, timeout, TimeUnit.SECONDS);
    }

    /**
     * 缓存基本数据，含过期时间，单位自定义
     *
     * @param key
     * @param value
     * @param <T>
     */
    public <T> void setCacheObject(String key, T value, int timeout, TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
    }

    /**
     * 获取缓存基本数据
     *
     * @param key
     * @param <T>
     * @return
     */
    public <T> T getCacheObject(String key) {
        ValueOperations<Object, T> ops = redisTemplate.opsForValue();
        return ops.get(key);
    }

    /**
     * 删除数据
     *
     * @param key
     * @return
     */
    public boolean delCacheObject(String key) {
        return redisTemplate.delete(key);
    }

    /**
     * 设置过期时间,自定义单位
     *
     * @param key
     * @param timeout
     * @param timeUnit
     * @return
     */
    public boolean expire(String key, long timeout, TimeUnit timeUnit) {
        return redisTemplate.expire(key, timeout, timeUnit);
    }

    /**
     * 设置过期时间，单位秒
     *
     * @param key
     * @param timeout
     * @return
     */
    public boolean expire(String key, long timeout) {
        return expire(key, timeout, TimeUnit.SECONDS);
    }

    /**
     * 判断缓存中是否有某个 key
     *
     * @param key
     * @return
     */
    public boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    /**
     * 设置 BitMap
     *
     * @param key
     * @param offset
     * @param bool
     * @return
     */
    public boolean setBitMap(String key, int offset, boolean bool) {
        return redisTemplate.opsForValue().setBit(key, offset, bool);
    }

    /**
     * 获取 BitMap
     *
     * @param key
     * @param offset
     * @return
     */
    public boolean getBitMap(String key, int offset) {
        return redisTemplate.opsForValue().getBit(key, offset);
    }

    /**
     * 返回 BitMap 某个 key 1 的数量
     *
     * @param key
     * @return
     */
    public Long getBitMapCount(String key) {
        Long execute = (Long) redisTemplate.execute(new RedisCallback<Long>() {
            @Override
            public Long doInRedis(RedisConnection connection) throws DataAccessException {
                return connection.bitCount(key.getBytes());
            }
        });
        return execute;
    }

    /**
     * Zset 添加分数自定义
     *
     * @param key
     * @param value
     * @param increment
     * @param <T>
     * @return
     */
    public <T> Double zSetIncr(String key, T value, double increment) {
        return redisTemplate.opsForZSet().incrementScore(key, value, increment);
    }

    /**
     * Zset 添加分数固定加1
     *
     * @param key
     * @param value
     * @param increment
     * @param <T>
     * @return
     */
    public <T> Double zSetIncr(String key, T value) {
        return zSetIncr(key, value, 1);
    }

    /**
     * 查询 list，自定义
     *
     * @param key
     * @param start
     * @param end
     * @param <T>
     * @return
     */
    public <T> List<T> rangeList(String key, int start, int end) {
        return redisTemplate.opsForList().range(key, start, end);
    }

    /**
     * 查询 list，查询所有
     *
     * @param key
     * @param start
     * @param end
     * @param <T>
     * @return
     */
    public <T> List<T> rangeListAll(String key) {
        return redisTemplate.opsForList().range(key, 0, -1);
    }

    /**
     * 操作 list 头部添加
     *
     * @param key
     * @param value
     * @param <T>
     * @return
     */
    public <T> Long lpush(String key, T value) {
        return redisTemplate.opsForList().leftPush(key, value);
    }

    /**
     * 查询 zset 数据，降序排列
     * @param key
     * @param start
     * @param end
     * @return
     * @param <T>
     */
    public <T> Set<T> zSetOrderByDesc(String key, int start, int end) {
        return redisTemplate.opsForZSet().reverseRange(key, start, end);
    }

    /**
     * 查询 zset 全部数据，降序排列
     * @param key
     * @param start
     * @param end
     * @return
     * @param <T>
     */
    public <T> Set<T> zSetOrderByDesc(String key) {
        return zSetOrderByDesc(key, 0, -1);
    }

    /**
     * 操作 zSet，含 score
     * @param key
     * @return
     * @param <T>
     */
    public Set<ZSetOperations.TypedTuple> zSetWithScore(String key) {
        return redisTemplate.opsForZSet().reverseRangeWithScores(key, 0, -1);
    }
}
