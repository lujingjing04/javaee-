package com.example.demo.mapper;

import com.example.demo.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    void queryAllUser() {
        List<User> userList=userMapper.queryAllUser();
        System.out.println(userList);
    }

    @Test
    void queryById() {
        User user=userMapper.queryById(2);
        System.out.println(user);
    }

    @Test
    void insert() {
        User user=new User();
        user.setUsername("zhaoliu");
        user.setAge(20);
        user.setPassword("88888");
        user.setGender("男");
        userMapper.insert(user);
        Integer count=userMapper.insert(user);
        System.out.println("数据添加条数:"+count+",数据id:"+user.getId());

    }
}