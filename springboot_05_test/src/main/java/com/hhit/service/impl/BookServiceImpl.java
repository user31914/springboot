package com.hhit.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhit.domain.Book;
import com.hhit.mapper.BookMapper;
import com.hhit.service.BookService;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {
}
