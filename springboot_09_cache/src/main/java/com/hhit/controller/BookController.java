package com.hhit.controller;

import com.hhit.domain.Book;
import com.hhit.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/books")
public class BookController {
    @Resource
    private BookService service;

    @GetMapping("/{id}")
    public Book getById(@PathVariable Integer id) {
        return service.getById(id);
    }
}
