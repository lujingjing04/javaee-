package com.example.demo.mapper;

import com.example.demo.model.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ArticleMapper {
    @Select("select ta.id,ta.title,ta.content,ta.uid,tb.username,tb.age,tb.gender " +
            "from articleinfo ta left join user_info tb on ta.uid=tb.id " +
            "where ta.id=#{id}")
    Article selectUserByUid(Integer id);
}
