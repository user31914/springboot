package com.hhit;

import com.hhit.service.SendMailService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
class Springboot13MailApplicationTests {
    @Resource
    private SendMailService service;
    @Test
    void contextLoads() {
        service.sendMsg();
    }

}
