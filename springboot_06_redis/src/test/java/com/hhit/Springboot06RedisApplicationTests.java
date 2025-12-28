package com.hhit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

@SpringBootTest
class Springboot06RedisApplicationTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    void set() {
        ValueOperations ops = redisTemplate.opsForValue();
        ops.set("name", "张三");
    }

    @Test
    void get() {
        ValueOperations ops = redisTemplate.opsForValue();
        Object name = ops.get("name");
        System.out.println(name);

    }

    @Test
    void hset() {
        HashOperations ops = redisTemplate.opsForHash();
        ops.put("msg", "c", "csn");
    }

    @Test
    void hget() {
        HashOperations ops = redisTemplate.opsForHash();
        System.out.println(ops.get("msg", "c"));

    }
}
