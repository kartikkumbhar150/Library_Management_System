package com.library.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.service.*;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;


    @GetMapping("/")
    public BookService getStudent(){
        return bookService;
    }
    
}
