package com.hhit.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hhit.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class BookServiceTestCase {

    @Resource
    private IBookService bookService;

    @Test
    void testGetById() {
        System.out.println(bookService.getById(5));
    }

    @Test
    void testSave() {
        Book book = new Book();
        book.setName("就这样过英语四级").setType("英语四级指导书籍").setDescription("一本英语教辅资料");
        bookService.save(book);
    }

    @Test
    void testDelete() {
        bookService.removeById(14);
    }

    @Test
    void updateById() {
        Book book = new Book();
        book.setId(11).setName("就这样过英语四级").setType("英语四级指导书籍").setDescription("一本刘晓燕老师写的英语教辅资料");
        bookService.updateById(book);
    }


    @Test
    void testGetByPage() {
        IPage<Book> page = new Page<>(1,5);
        bookService.page(page);
        System.out.println(page.getRecords());
    }
}
