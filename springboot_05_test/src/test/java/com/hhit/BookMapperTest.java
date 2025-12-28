package com.hhit;

import com.hhit.domain.Book;
import com.hhit.service.BookService;
import com.hhit.service.impl.BookServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Rollback(value = false)
public class BookMapperTest {
    @Autowired
    private BookService service;
    @Test
    void testSave(){
        Book book = new Book();
        book.setName("Java基础").setType("Java入门教材").setDescription("Java入门基础");
        service.save(book);
    }
}
