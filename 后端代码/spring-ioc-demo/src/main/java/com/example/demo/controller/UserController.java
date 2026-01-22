package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

//存储对象到spring中
@Controller
public class UserController {
    //注入方法1：属性注入
    @Autowired
    private UserService userService;

    @Autowired
    @Resource(name="user2")
    private User user;
    public void sayHi(){
        System.out.println("hi,Controller...");
        userService.sayHi();
        System.out.println(user);
    }
}
