package com.hhit.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hhit.controller.utils.R;
import com.hhit.domain.Book;
import com.hhit.service.IBookService;
import netscape.javascript.JSException;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Resource
    private IBookService service;

    @PostMapping
    public R save(@RequestBody Book book) {

        if (book.getName().equals("123")) {
            throw new JSException();
        }
        Boolean flag = service.save(book);
        return new R(flag, flag ? "添加成功^_^" : "添加失败-_-");
    }

    @DeleteMapping("/{id}")
    public R deleteById(@PathVariable Integer id) {
        return new R(service.removeById(id));
    }

    @PutMapping
    public R updateById(@RequestBody Book book) {
        boolean flag = service.updateById(book);
        return new R(flag,flag?"修改成功^_^":"修改失败-_-");
    }

    @GetMapping("/{id}")
    public R selectById(@PathVariable Integer id) {
        System.out.println("test hot deploy");
        System.out.println("test hot deploy");
        System.out.println("test hot deploy");
        return new R(true, service.getById(id));
    }

    @GetMapping
    public R selectList() {
        return new R(true, service.list());
    }

    @GetMapping("/{currentPage}/{pageSize}")
    public R getPage(@PathVariable int currentPage, @PathVariable int pageSize,Book book) {
        IPage<Book> page = service.getPage(currentPage, pageSize,book);
        if (currentPage > page.getPages()) {
            page = service.getPage((int) page.getPages(), pageSize,book);
        }
        return new R(true, page);
    }
}
