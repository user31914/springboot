package com.hhit.dao;

import com.hhit.domain.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface BookDao {
    @Select("select * from table_book where id = #{id}")
    Book selectById(Integer id);
}
