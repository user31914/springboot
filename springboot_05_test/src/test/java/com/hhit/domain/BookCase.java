package com.hhit.domain;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "testcase.bookcase")
public class BookCase {
    private int id;
    private int id2;
    private String name;
    private int type;
    private String uuid;
    private long publishTime;
}
