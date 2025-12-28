package com.hhit.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hhit.domain.Book;

import java.util.List;

public interface BookService {
    Boolean save(Book book);

    Boolean deleteById(Integer id);

    Boolean update(Book book);

    Book selectById(Integer id);

    List<Book> selectAll();

    IPage<Book> getByPage(int currentPage,int pageSize);
}
