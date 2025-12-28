package com.hhit;

import com.hhit.domain.Book;
import com.hhit.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@SpringBootTest
class Springboot06Sql2ApplicationTests {
    @Autowired
    private BookService service;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void contextLoads() {
        String sql = "insert into tab_book values (default,'spring2','spring2','spring2')";
        jdbcTemplate.update(sql);
    }

    @Test
    void testQuery(){
        String sql = "select * from tab_book ";

        List<Book> list = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getInt("id"));
            book.setType(rs.getString("type"));
            book.setName(rs.getString("name"));
            book.setDescription(rs.getString("description"));
            return book;
        });
        System.out.println(list);
    }

    @Test
    void useMybatis(){
        service.getById(2);
    }

}
