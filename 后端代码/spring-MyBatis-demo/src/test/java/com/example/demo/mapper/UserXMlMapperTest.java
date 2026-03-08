package com.example.demo.mapper;

import com.example.demo.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserXMlMapperTest {
    @Autowired UserXMlMapper userXMlMapper;

    @Test
    void queryAllUser() {
        List<User> userList=userXMlMapper.queryAllUser();
        System.out.println(userList);
    }

    @Test
    void insertUser() {
        User user=new User();
        user.setUsername("zhaoliu");
        user.setAge(20);
        user.setPassword("88888");
        user.setGender("男");
        userXMlMapper.insertUser(user);
        Integer count= userXMlMapper.insertUser(user);
        System.out.println("数据添加条数:"+count+",数据id:"+user.getId());
    }

    @Test
    void deleteUser() {
        userXMlMapper.deleteUser(13);
    }

    @Test
    void updateUser() {
        User user=new User();
        user.setId(12);
        user.setUsername("wanghua");
        userXMlMapper.updateUser(user);
    }

    @Test
    void insertUserByCondition() {
        User user=new User();
//       user.setAge(10);
//       user.setGender("女");
       user.setUsername("小明");
       user.setPassword("123");
       userXMlMapper.insertUserByCondition(user);
    }

    @Test
    void queryUserByCondition() {
        User user=new User();
        user.setAge(19);
        user.setGender("男");
        List<User> userList=userXMlMapper.queryUserByCondition(user);
    }

    @Test
    void updateUserByCondition() {
        User user=new User();
        user.setId(11);
        user.setUsername("小李");
        userXMlMapper.updateUserByCondition(user);
    }

    @Test
    void deleteByIds() {
        List<Integer> ids= Arrays.asList(3,4,5,6);
        userXMlMapper.deleteByIds(ids);
    }
}