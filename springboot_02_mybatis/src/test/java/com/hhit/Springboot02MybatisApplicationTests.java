package com.hhit;

import com.hhit.dao.BookDao;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
class Springboot02MybatisApplicationTests {
    @Resource
    private BookDao dao;
    @Test
    void contextLoads() {
        System.out.println(dao.getById(12));
    }

}
