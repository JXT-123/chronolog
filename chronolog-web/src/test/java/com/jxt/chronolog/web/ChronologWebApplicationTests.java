package com.jxt.chronolog.web;

import com.jxt.chronolog.common.utils.RedisUtil;
import com.jxt.chronolog.domain.entity.SecurityUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ChronologWebApplicationTests {
    @Autowired
    private RedisUtil redisUtil;

    @Test
    void contextLoads() {
        String str = "this is context";
        String key =  "test";
        redisUtil.set(key, str);

        System.out.println(redisUtil.get(key));

    }

}
