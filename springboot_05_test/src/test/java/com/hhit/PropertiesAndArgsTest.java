package com.hhit;

import com.hhit.domain.BookCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest(properties = {"test.prop=value1"}, args = {"--test.prop=value2"})
public class PropertiesAndArgsTest {
    @Value("${test.prop}")
    private String msg;
    @Resource
    private BookCase bookCase;

    @Test
    void testProperties() {
        System.out.println(msg);
        System.out.println(bookCase);
    }
}
