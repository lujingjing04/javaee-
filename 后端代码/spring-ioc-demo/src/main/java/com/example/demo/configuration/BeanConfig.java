package com.example.demo.configuration;

import com.example.demo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class BeanConfig {
    @Bean
    public User user1(){
        User user =new User();
        user.setName("zhangsang");
        user.setAge(20);
        return user;
    }

    @Bean
    public User user2(){
        User user =new User();
        user.setName("lisi");
        user.setAge(20);
        return user;
    }
}
