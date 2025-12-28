package com.hhit.controller;

import com.hhit.domain.Book;
import com.hhit.service.BookService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Resource
    private BookService service;

    @GetMapping("/{id}")
    public Book getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public boolean save(Book book) {
        return service.save(book);
    }

    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable Integer id) {
        return service.deleteById(id);
    }

    @PutMapping
    public boolean updateById(Book book) {
        return service.update(book);
    }
    @GetMapping
    public List<Book> selectAll(){
        return  service.getAll();
    }
}
