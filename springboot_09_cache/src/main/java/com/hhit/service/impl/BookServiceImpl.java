package com.hhit.service.impl;

import com.hhit.domain.Book;
import com.hhit.mapper.BookMapper;
import com.hhit.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Resource
    private BookMapper mapper;

    //private HashMap<Integer, Book> cache = new HashMap<>();
//    @Override
//    public Book getById(Integer id) {
//        Book book = cache.get(id);
//        if (book != null) {
//            return book;
//        } else {
//            Book book1 = mapper.selectById(id);
//            cache.put(id, book1);
//            return book1;
//        }
    // }
    @Override
    @Cacheable(value = "cachespace", key = "#id")
    public Book getById(Integer id) {
        return mapper.selectById(id);
    }

    @Override
    public boolean save(Book book) {
        return mapper.insert(book) > 0;
    }

    @Override
    public boolean deleteById(Integer id) {
        return mapper.deleteById(id) > 0;
    }

    @Override
    public boolean update(Book book) {
        return mapper.updateById(book) > 0;
    }


    @Override
    public List<Book> getAll() {
        return mapper.selectList(null);
    }
}
