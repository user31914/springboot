package com.hhit;

import com.hhit.dao.BookDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
class Springboot02MybatisPlusApplicationTests {
    @Autowired
    private BookDao dao;
    @Test
    void contextLoads() {
        System.out.println(dao.selectList(null));

    }

}
