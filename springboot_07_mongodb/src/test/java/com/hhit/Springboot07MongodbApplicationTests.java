package com.hhit;

import com.hhit.domain.Book;
import com.mongodb.client.result.DeleteResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.List;

@SpringBootTest
class Springboot07MongodbApplicationTests {
    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    void contextLoads() {
        Book book = new Book();
        book.setId(2);
        book.setType("springmvc");
        book.setName("springmvc");
        book.setDescription("springmvc");
        mongoTemplate.save(book);
    }

    @Test
    void testFind() {
        List<Book> list = mongoTemplate.findAll(Book.class);
        list.forEach(System.out::println);
    }

    @Test
    void testRemove(){
        //将id为1的数据移除
        Query query = Query.query(Criteria.where("id").is(1));
         mongoTemplate.remove(query, Book.class);
    }

    @Test
    void testUpdate(){
        Query query = new Query(Criteria.where("id").is(1));
        Update update = new Update().set("name","spring-mybatis");
        mongoTemplate.upsert(query,update,Book.class);
    }
}
