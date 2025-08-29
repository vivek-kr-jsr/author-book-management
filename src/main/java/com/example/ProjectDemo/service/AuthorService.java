package com.example.ProjectDemo.service;

import com.example.ProjectDemo.dto.AuthorBookRequest;
import com.example.ProjectDemo.model.Author;
import com.example.ProjectDemo.model.Book;
import com.example.ProjectDemo.repository.AuthorRepository;
import com.example.ProjectDemo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    public Author addAuthorWithBooks(AuthorBookRequest request) {
        // Check if author exists
        Author author = authorRepository.findByNameIgnoreCase(request.getAuthorName())
                .orElseGet(() -> {
                    Author newAuthor = new Author();
                    newAuthor.setName(request.getAuthorName());
                    return authorRepository.save(newAuthor);
                });

        // Create Book entities and assign author
        List<Book> books = request.getBooks().stream()
                .map(bookDto -> {
                    Book book = new Book();
                    book.setTitle(bookDto.getTitle());
                    book.setAuthor(author);
                    return book;
                }).collect(Collectors.toList());

        // Save all books
        bookRepository.saveAll(books);

        // Attach books to author and return
        author.setBooks(books);
        return author;
    }

    // Search books by author name
    public List<Book> searchBooksByAuthor(String keyword) {
        return bookRepository.searchBookByAuthor(keyword);
    }


}
