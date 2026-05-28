package com.example.ex1.service.impl;

import com.example.ex1.model.Book;
import com.example.ex1.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    public BookServiceImpl() {
        books.add(new Book(nextId++, "Clean Code", "Robert C. Martin", 150000.0));
        books.add(new Book(nextId++, "Java Core", "Rikkei Academy", 120000.0));
    }

    @Override
    public List<Book> getAllBooks() {
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Book createBook(Book book) {
        if (book.getTitle() == null || book.getAuthor() == null || book.getPrice() == null) {
            return null;
        }

        book.setId(nextId++);
        books.add(book);
        return book;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPrice(book.getPrice());

        return existingBook;
    }

    @Override
    public boolean deleteBook(Long id) {
        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return false;
        }

        books.remove(existingBook);
        return true;
    }
}