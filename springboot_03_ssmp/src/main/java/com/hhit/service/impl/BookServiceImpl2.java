package com.hhit.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hhit.domain.Book;
import com.hhit.mapper.BookMapper;
import com.hhit.service.BookService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class BookServiceImpl2 implements BookService {
    @Resource
    private BookMapper mapper;

    @Override
    public Boolean save(Book book) {
        return mapper.insert(book) > 0;
    }

    @Override
    public Boolean deleteById(Integer id) {
        return mapper.deleteById(id) > 0;
    }

    @Override
    public Boolean update(Book book) {
        return mapper.updateById(book) > 0;
    }

    @Override
    public Book selectById(Integer id) {
        return mapper.selectById(id);
    }

    @Override
    public List<Book> selectAll() {
        return mapper.selectList(null);
    }

    @Override
    public IPage<Book> getByPage(int currentPage, int pageSize) {
        IPage page = new Page(currentPage,pageSize);
        mapper.selectPage(page,null);
        return page;
    }
}
