package com.hhit;

import com.config.MsgConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import javax.annotation.Resource;

@Import(value = MsgConfig.class)
@SpringBootTest
public class ConfigurationTest {

    @Resource
    private String msg;
    @Test
    void testConfiguration() {
        System.out.println(msg);
    }
}
