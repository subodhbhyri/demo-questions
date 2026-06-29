package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping("/books")
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }

    @PutMapping("/books/{id}/borrow")
    public ResponseEntity<Book> borrowBook(@PathVariable int id){
        Book book = bookService.borrowBook(id);
        if(book == null){
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok(book);
    }

    @PutMapping("/books/{id}/return")
    public ResponseEntity<Book> returnBook(@PathVariable int id){
        Book book = bookService.returnBook(id);
        if(book == null){
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable int id){
        Book book = bookService.deleteBook(id);
        if(book == null){
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok(book);
    }

}
