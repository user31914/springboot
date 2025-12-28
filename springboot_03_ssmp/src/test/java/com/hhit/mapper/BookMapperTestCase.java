package com.hhit.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hhit.domain.Book;
import org.apache.logging.log4j.util.Strings;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BookMapperTestCase {
    @Autowired
    private BookMapper mapper;
    @Test
    void testGetById() {
        System.out.println(mapper.selectById(12));
    }

    @Test
    void testInsert(){
        Book book = new Book();
        book.setType("文学类");
        book.setName("红楼梦");
        book.setDescription("这是一本文学名著");
        mapper.insert(book);
    }

    @Test
    void deleteBook(){
        mapper.deleteById(13);
    }

    @Test
    void updateBook(){
        Book book = new Book();
        book.setId(12);
        book.setType("文学类");
        book.setName("红楼梦");
        book.setDescription("这是一本文学名著");
        mapper.updateById(book);
    }

    @Test
    void selectAll(){
        mapper.selectList(null);
    }

    @Test
    void selectPage(){
        IPage page = new Page(3,5);
        mapper.selectPage(page,null);
        System.out.println(page.getCurrent());
        System.out.println(page.getSize());
        System.out.println(page.getTotal());
        System.out.println(page.getPages());
        System.out.println(page.getRecords());
    }

    @Test
    void selectByCondition(){
        IPage page = new Page(1,10);
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("name","Spring");
        mapper.selectPage(page,queryWrapper);
    }

    @Test
    void selectByCondition2(){
        IPage page = new Page(1,10);
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        String name = "Spring";
        wrapper.like(Strings.isNotEmpty(name),Book::getName,name);
        mapper.selectPage(page,wrapper);
    }
}
