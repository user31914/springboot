package com.hhit.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.print.DocFlavor;

@RestController
@RequestMapping("/book")
public class BookController {

    @Value("${city}")
    private String city1;
    @Value("${users.name}")
    private String name1;
    @Value("${likes[1]}")
    private String like1;
    @Value("${users2[2].age}")
    private String age1;
    @Value("${center.msgDir}")
    private String dir;
    @Value("${lesson}")
    private String lesson;

    @Resource
    private Environment env;
    @Resource
    private MyDataSource dataSource;
    @GetMapping
    public String getById() {
        System.out.println("springboot is running");
        System.out.println("city1====>" + city1);
        System.out.println("name1====>" + name1);
        System.out.println("like1====>" + like1);
        System.out.println("age1====>" + age1);
        System.out.println("dir====>" + dir);
        System.out.println("lesson====>" + lesson);
        System.out.println(env.getProperty("center.msgDir"));
        System.out.println("-----------------------------");
        System.out.println(dataSource);
        return "springboot is running...";
    }
}
