package com.hhit;

import com.hhit.dao.BookDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Springboot02DruidApplicationTests {

    @Autowired
    private BookDao dao;
    @Test
    void contextLoads() {
        System.out.println(  dao.selectById(6));
    }

}
