package com.hhit.service.impl;

import com.alicp.jetcache.anno.*;
import com.hhit.domain.Book;
import com.hhit.mapper.BookMapper;
import com.hhit.service.BookService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Resource
    private BookMapper mapper;

    @Override
    @Cached(name = "book_",key = "#id",cacheType = CacheType.REMOTE)
    //@CacheRefresh(refresh = 5)
    public Book getById(Integer id) {
        return mapper.selectById(id);
    }

    @Override
    public boolean save(Book book) {
        return mapper.insert(book) > 0;
    }

    @Override
    @CacheInvalidate(name = "book_",key = "#id")
    public boolean deleteById(Integer id) {
        return mapper.deleteById(id) > 0;
    }

    @Override
    @CacheUpdate(name = "book_",key = "#book.id",value = "#book")
    public boolean update(Book book) {
        return mapper.updateById(book) > 0;
    }


    @Override
    public List<Book> getAll() {
        return mapper.selectList(null);
    }
}
