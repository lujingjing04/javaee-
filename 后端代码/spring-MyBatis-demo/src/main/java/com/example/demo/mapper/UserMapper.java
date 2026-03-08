package com.example.demo.mapper;

import com.example.demo.model.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    //查询所有对象
    @Select("select username,`password`,age,gender from user_info")
    public List<User> queryAllUser();
    @Select("select username,`password`,age,gender from user_info where id=#{id}")
    User queryById(@Param("userid") Integer id);
    @Options(useGeneratedKeys =true,keyProperty = "id")
    @Insert("insert into user_info(username,`password`,age,gender) values (#{username},#{password},#{age},#{gender}) ")
    Integer insert(User user);
    @Delete("delete from user_info where id=#{id}")
    void delete(Integer id);
    @Update("update user_info set username=#{username} where id=#{id}")
    void update(User user);
}
