package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book addBook(Book book) {
        book.setStatus("AVAILABLE");
        return bookRepository.save(book);
    }

    public Book borrowBook(int id) {
        // TODO: find book, if status is AVAILABLE set to BORROWED and save, else return null
        if(bookRepository.existsById(id)) {
            Book book = bookRepository.findById(id).get();
            if(book.getStatus().equals("AVAILABLE")){
                book.setStatus("BORROWED");
            }
            return bookRepository.save(book);
        }
        return null;
    }

    public Book returnBook(int id) {
        // TODO: find book, if status is BORROWED set to RETURNED and save, else return null
        if(bookRepository.existsById(id)) {
            Book book = bookRepository.findById(id).get();
            if(book.getStatus().equals("BORROWED")){
                book.setStatus("RETURNED");
            }
            return bookRepository.save(book);
        }
        return null;
    }

    public Book deleteBook(int id) {
        // TODO: find book, delete it, return the deleted book
        if(bookRepository.existsById(id)) {
            Book book = bookRepository.findById(id).get();
            bookRepository.delete(book);
            return book;
        }
        return null;
    }
}