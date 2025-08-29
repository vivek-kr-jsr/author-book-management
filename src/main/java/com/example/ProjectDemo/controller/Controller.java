package com.example.ProjectDemo.controller;

import com.example.ProjectDemo.model.Author;
import com.example.ProjectDemo.model.Book;
import com.example.ProjectDemo.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.ProjectDemo.dto.AuthorBookRequest;

import java.util.List;

@RestController
@RequestMapping("/books/api/v1")
public class Controller {

    @Autowired
    private AuthorService authorService;


    @PostMapping("/authors/addWithBooks")
    public Author addAuthorWithBooks(@RequestBody AuthorBookRequest request) {
        return authorService.addAuthorWithBooks(request);
    }

    @GetMapping("/search")
    public List<Book> searchBooksByAuthor(@RequestParam String keyword) {
        return authorService.searchBooksByAuthor(keyword);
    }


}
