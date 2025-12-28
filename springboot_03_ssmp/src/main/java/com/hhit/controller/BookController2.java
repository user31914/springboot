package com.hhit.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hhit.domain.Book;
import com.hhit.service.IBookService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RequestMapping("/books")
public class BookController2 {

    @Resource
    private IBookService service;

    @PostMapping
    public boolean save(@RequestBody Book book) {
        return service.save(book);
    }

    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable Integer id) {
        return service.removeById(id);
    }

    @PutMapping
    public boolean updateById(@RequestBody Book book) {
        return service.updateById(book);
    }

    @GetMapping("/{id}")
    public Book selectById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @GetMapping
    public List<Book> selectList() {
        return service.list();
    }

    @GetMapping("/{currentPage}/{pageSize}")
    public IPage<Book> getPage(@PathVariable int currentPage,@PathVariable int pageSize){
      return   service.getPage(currentPage,pageSize);
    }
}
