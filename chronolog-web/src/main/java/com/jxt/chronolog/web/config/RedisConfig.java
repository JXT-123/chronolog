package com.jxt.chronolog.web.config;

import com.alibaba.fastjson2.filter.ContextAutoTypeBeforeHandler;
import com.jxt.chronolog.common.utils.FastJson2JsonRedisSerializer;
import com.jxt.chronolog.common.utils.RedisUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;


/**
 * @description: Redis配置类
 * @author: JXT
 * @date: 2025-09-11 21:50
 * @version: 1.0
 */

@Configuration
public class RedisConfig {

    /**
     * 自定义 RedisTemplate，解决默认序列化问题
     *
     */

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(redisConnectionFactory);

        // value 使用 Fastjson2 序列化 (支持自动类型识别)
        FastJson2JsonRedisSerializer<Object> fastJson2JsonRedisSerializer
                = new FastJson2JsonRedisSerializer<>(Object.class);//或指定具体基类

        // 设置序列化方式
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(fastJson2JsonRedisSerializer);

        redisTemplate.setHashKeySerializer(new StringRedisSerializer());
        redisTemplate.setHashValueSerializer(fastJson2JsonRedisSerializer);

        // 初始化模板
        redisTemplate.afterPropertiesSet();
        return redisTemplate;
    }

    @Bean
    public RedisUtil redisUtil(RedisTemplate<String, Object> redisTemplate) {
        RedisUtil redisUtil = new RedisUtil();
        redisUtil.setRedisTemplate(redisTemplate);
        return redisUtil;
    }


}
