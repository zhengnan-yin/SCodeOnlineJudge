package com.space.ojcms.common.config.redis;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.util.ResourceUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/4 14:56
 */
@Configuration
@EnableCaching
@Slf4j
public class RedisConfig {
    @Bean
    public RedisTemplate<Object, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<Object, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        FastJson2JsonRedisSerializer serializer = new FastJson2JsonRedisSerializer(Object.class);

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(serializer);

        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(serializer);
        return template;
    }

    /**
     * 限流脚本对象
     *
     * @return
     */
    // @Bean
    public DefaultRedisScript<Long> rateLimiterScript1() {
        String script = null;
        try {
            String absolutePath = ResourceUtils.getFile("classpath:lua/rateLimitScript.lua").getAbsolutePath();
            script = new String(Files.readAllBytes(Paths.get(absolutePath)), StandardCharsets.UTF_8);
        } catch (IOException e) {
            log.info("lua脚本解析异常");
            throw new RuntimeException(e);
        }
        DefaultRedisScript<Long> redisScript = new DefaultRedisScript<>();
        redisScript.setScriptText(script);
        redisScript.setResultType(Long.class);
        return redisScript;
    }

    @Bean
    public DefaultRedisScript<Long> rateLimiterScript() {
        String script = limitScript();
        DefaultRedisScript<Long> redisScript = new DefaultRedisScript<>();
        redisScript.setScriptText(script);
        redisScript.setResultType(Long.class);
        return redisScript;
    }

    private String limitScript() {
        return "--[[获取key]]\n" +
                "local key = KEYS[1]\n" +
                "--[[获取限流时间]]\n" +
                "local time = tonumber(ARGV[1])\n" +
                "--[[获取限流次数]]\n" +
                "local count = tonumber(ARGV[2])\n" +
                "--[[获取当前接口访问次数]]\n" +
                "local curr = redis.call('get', key)\n" +
                "--[[如果能获取到，并且大于限流次数，直接返回]]\n" +
                "if curr and tonumber(curr) > count then\n" +
                "    return tonumber(curr)\n" +
                "end\n" +
                "--[[否则，次数+1]]\n" +
                "curr = redis.call('incr', key)\n" +
                "--[[如果是第一次访问，设置过期时间]]\n" +
                "if tonumber(curr) == 1 then\n" +
                "    redis.call('expire', key, time)\n" +
                "end\n" +
                "--[[返回当前次数]]\n" +
                "return tonumber(curr)";
    }
}
