package com.springproject.bookstore.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springproject.bookstore.dto.Bookdto;
import com.springproject.bookstore.entity.Book;
import com.springproject.bookstore.mapper.Bookmapper;
import com.springproject.bookstore.service.BookService;





@RestController
@RequestMapping("/bookstore")
public class BookStoreController {

    BookService bookService;

    public BookStoreController(BookService bookService){

        this.bookService = bookService;
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcomeMessage(){

        return new ResponseEntity<>("Welcome to the Book Store", HttpStatus.OK);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Bookdto> getBook(@PathVariable String bookId) {

        Bookdto bookdto = bookService.getBook(bookId);
        return new ResponseEntity<>(bookdto, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Bookdto>> getAllBooks() {
       
        List<Bookdto> bookdtoList = bookService.getAllBooks();

        return new ResponseEntity<>(bookdtoList, HttpStatus.OK);
    }

    @PutMapping("/")
    public ResponseEntity<Bookdto> createBook(@RequestBody Bookdto bookdto) {

        Bookdto bookdto1 = bookService.createBook(bookdto);

       return new ResponseEntity<>(bookdto1, HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<Bookdto> updateBook(@RequestBody Bookdto bookdto) {
        
        Bookdto bookdto1 = bookService.updateBookName(bookdto);
        return new ResponseEntity<>(bookdto1, HttpStatus.OK);
    }
    
    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable String bookId){

        bookService.deleteBookByBookId(bookId);
        return new ResponseEntity<>("Book data deleted for book id "+bookId, HttpStatus.OK);
    }
    
    
    
}