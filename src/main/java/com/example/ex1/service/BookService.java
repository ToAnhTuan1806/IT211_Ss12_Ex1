package com.example.ex1.service;


import com.example.ex1.model.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();

    Book getBookById(Long id);

    Book createBook(Book book);

    Book updateBook(Long id, Book book);

    boolean deleteBook(Long id);
}