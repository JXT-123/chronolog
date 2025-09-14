package com.jxt.chronolog.common.utils;


import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.Filter;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * @description: 基于 Fastjson2 的 Redis 序列化器: 序列化、反序列化 、白名单安全控制、支持自动类型识别
 * @author: JXT
 * @date: 2025-09-11 21:52
 * @version: 1.0
 *
 * TODO 添加白名单安全控制,自动类型识别
 */

public class FastJson2JsonRedisSerializer<T> implements RedisSerializer<T> {

    // 序列化对象类型
    private final Class<T> clazz;

    public static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

    // 自动类型识别过滤器（用于反序列化时识别类型）
    private static final Filter AUTO_TYPE_FILTER = JSONReader.autoTypeFilter(
            "com.jxt.chronolog.domain.entity.*",
            "org.springframework.security.core.authority"
    );

    /**
     * 构造
     * 保存泛型类型 clazz，用于反序列化时指定目标类，确保能正确还原为原始对象类型
     * */
    public FastJson2JsonRedisSerializer(Class<T> clazz) {
        super();
        this.clazz = clazz;
    }


    /**
     * 序列化
     * */
    @Override
    public byte[] serialize(T t) throws SerializationException {
        if (t == null) {
            return new byte[0];
        }
        try {
            // 使用Fastjson2序列化对象为JSON字符串
            String jsonString = JSON.toJSONString(t,
                    JSONWriter.Feature.WriteClassName, // 写入类名信息，便于反序列化
                    JSONWriter.Feature.IgnoreErrorGetter, // 忽略错误的getter方法
                    JSONWriter.Feature.NotWriteDefaultValue // 不写入默认值
            );
            return jsonString.getBytes(DEFAULT_CHARSET);
        } catch (Exception e) {
            throw new SerializationException("Could not serialize: " + e.getMessage(), e);
        }
    }

    /**
     * 带自动类型识别的反序列化方法（更安全的方式）
     *
     * @param bytes 字节数组
     * @return 反序列化后的对象
     */
    @Override
    public T deserialize(byte[] bytes) throws SerializationException {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        try {
            String jsonString = new String(bytes, DEFAULT_CHARSET);
            // 使用自动类型识别过滤器进行反序列化
            return JSON.parseObject(jsonString, clazz, AUTO_TYPE_FILTER);
        } catch (Exception e) {
            throw new SerializationException("Could not deserialize with autoType filter: " + e.getMessage(), e);
        }
    }

}
