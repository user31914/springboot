package com.hhit.springboot_06_sql;
import com.hhit.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Springboot06SqlApplicationTests {
    @Autowired
    private BookService service;

    @Test
    void contextLoads() {
        service.getById(1);
    }

}
