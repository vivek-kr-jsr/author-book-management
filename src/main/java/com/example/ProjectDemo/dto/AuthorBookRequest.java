package com.example.ProjectDemo.dto;

import java.util.List;

public class AuthorBookRequest {

    private String authorName;
    private List<BookDto> books;

    public AuthorBookRequest() {
    }

    public AuthorBookRequest(String authorName, List<BookDto> books) {
        this.authorName = authorName;
        this.books = books;
    }

    // Getters & Setters
    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public List<BookDto> getBooks() {
        return books;
    }

    public void setBooks(List<BookDto> books) {
        this.books = books;
    }

    // Inner DTO class for Book
    public static class BookDto {
        private String title;

        public BookDto() {
        }

        public BookDto(String title) {
            this.title = title;
        }

        // Getter & Setter
        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }
}
