package com.library.service;

import com.library.model.Book;
import com.library.repo.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// The annotation is important for other annotation like autowired for declaring this class as a spring bean.
@Service 
public class BookService {

    //Autowired is used to automatically inject dependencies into the class.
    // Book repository is a spring bean.
    // What is a bean ? A bean is simply an objects which spring creates , manages and injects for you.
    // Ioc inversion of control , it is basically where object creation
    // is given to the container , which also manages the dependency management
    // ioc is responsible for creating dependencies.
    // with ioc you dont have to create dependencies , ioc does it ofr you.

    @Autowired
    private  BookRepository bookRepository;

    public Book addBook(Book book){
        return bookRepository.save(book);
    }

    public Book deleteBook(Book book){
        bookRepository.delete(book);
        return book;
    }
}
