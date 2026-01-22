package com.example.demo.controller;

import com.example.demo.repository.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @Autowired
    private Student student;

    @RequestMapping("getstudent")
    public String getStudent(){
        return student.toString();
    }
}
