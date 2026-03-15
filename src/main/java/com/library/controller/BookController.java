
package com.library.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.library.model.Book;
import com.library.repository.BookRepository;

@RestController
@RequestMapping("/books")
public class BookController {

 private final BookRepository bookRepository;

 public BookController(BookRepository bookRepository) {
  this.bookRepository = bookRepository;
 }

 @GetMapping
 public List<Book> getAllBooks() {
  return bookRepository.findAll();
 }

 @PostMapping
 public Book addBook(@RequestBody Book book) {
  return bookRepository.save(book);
 }

}
