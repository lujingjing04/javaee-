package com.example.demo.mapper;

import com.example.demo.model.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserXMlMapper {
    List<User> queryAllUser();
    Integer insertUser(User user);
    Integer deleteUser(Integer id);
    Integer updateUser(User user);
    Integer insertUserByCondition(User user);
    List<User> queryUserByCondition(User user);
    Integer updateUserByCondition(User user);
    Integer deleteByIds(List<Integer> ids);
}
