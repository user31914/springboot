package com.hhit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Springboot04ConfigurationApplicationTests {
    @Value("${datasource.password}")
    private String pwd;

    @Test
    void contextLoads() {
        System.out.println(pwd);
    }

}
