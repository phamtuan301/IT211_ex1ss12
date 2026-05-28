package com.example.ex1ss12.service;

import com.example.ex1ss12.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;

    public BookService() {
        books.add(new Book(currentId++, "Clean Code", "Robert Martin", 20.0));
        books.add(new Book(currentId++, "Spring Boot", "John Doe", 15.0));
    }

    // GET ALL
    public List<Book> getAllBooks() {
        return books;
    }

    // GET BY ID
    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // CREATE
    public Book createBook(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    // UPDATE
    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());

        return existingBook;
    }

    // DELETE
    public boolean deleteBook(Long id) {

        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return false;
        }

        books.remove(existingBook);

        return true;
    }
}