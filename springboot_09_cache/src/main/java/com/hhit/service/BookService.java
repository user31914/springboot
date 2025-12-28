package com.hhit.service;

import com.hhit.domain.Book;

import java.util.List;

public interface BookService {
    boolean save(Book book);

    boolean deleteById(Integer id);

    boolean update(Book book);

    Book getById(Integer id);

    List<Book> getAll();
}
