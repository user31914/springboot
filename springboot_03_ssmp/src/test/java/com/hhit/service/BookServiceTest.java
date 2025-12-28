package com.hhit.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hhit.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class BookServiceTest {

    @Resource
    private BookService bookService;

    @Test
    void testGetById() {
        System.out.println(bookService.selectById(5));
    }

    @Test
    void testSave() {
        Book book = new Book();
        book.setName("就这样过英语四级").setType("英语四级指导书籍").setDescription("一本英语教辅资料");
        bookService.save(book);
    }

    @Test
    void testDelete() {
        bookService.deleteById(12);
    }

    @Test
    void updateById() {
        Book book = new Book();
        book.setId(14).setName("就这样过英语四级").setType("英语四级指导书籍").setDescription("一本刘晓燕老师写的英语教辅资料");
        bookService.update(book);
    }

    @Test
    void selectList() {
        System.out.println(bookService.selectAll());
    }

    @Test
    void testGetByPage() {
        IPage<Book> page = bookService.getByPage(1, 6);
        System.out.println(page.getRecords());
    }
}
