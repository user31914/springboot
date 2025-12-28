package com.hhit.dao.impl;

import com.hhit.dao.BookDao;
import org.springframework.stereotype.Repository;

@Repository
public class BookDaoImpl implements BookDao {
    @Override
    public void save() {
        System.out.println("book is saving...");
    }
}
