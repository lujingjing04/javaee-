package com.example.demo.controller;


import com.example.demo.model.BookInfo;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RequestMapping("/book")
@RestController
public class BookController {
    @Autowired
    private BookService bookService;
    @RequestMapping("getList")
    public List<BookInfo> getList() {

        //BookService bookService = new BookService();
        List<BookInfo> books = bookService.getBookList();

        return books;

    }
}

