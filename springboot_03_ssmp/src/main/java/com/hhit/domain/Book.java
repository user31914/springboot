package com.hhit.domain;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Book {
    private Integer id;
    private String type;
    private String name;
    private String description;
}
