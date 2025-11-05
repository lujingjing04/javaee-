package com.example.demo.model;

import lombok.Data;

@Data
public class BookInfo {
    private Integer id;
    private String bookName;
    private String author;
    private Integer count;
    private Double price;
    private String publish;
    private Integer status;
    private String statusCN;
}
