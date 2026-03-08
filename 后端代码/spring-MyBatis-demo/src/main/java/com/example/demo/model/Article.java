package com.example.demo.model;

import lombok.Data;

@Data
public class Article {
    private Integer id;
    private String title;
    private String content;
    private Integer uid;
    private String username;
    private Integer age;
    private String gender;
}
