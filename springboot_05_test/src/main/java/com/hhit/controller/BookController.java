package com.hhit.controller;

import com.hhit.domain.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/books")
public class BookController {

//    @GetMapping
//    public String getById(){
//        System.out.println("getById is running");
//        return "{'module:'getById'}";
//    }
        @GetMapping
    public Book getById(){
        System.out.println("getById is running");
        Book book = new Book();
        book.setId(1).setType("springboot").setName("springboot第二版").setDescription("关于springboot的书籍");
        return book;
    }
}
