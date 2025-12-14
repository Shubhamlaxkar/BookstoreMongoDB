package com.springproject.bookstore.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.springproject.bookstore.BookstoreApplication;
import com.springproject.bookstore.dto.Bookdto;
import com.springproject.bookstore.entity.Book;
import com.springproject.bookstore.mapper.Bookmapper;
import com.springproject.bookstore.repository.BookRepository;
import com.springproject.bookstore.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    BookRepository bookRepository;
    
    public BookServiceImpl(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    @Override
    public Bookdto getBook(String bookId) {
        
        Book book = bookRepository.findBookByBookId(bookId);
        Bookdto bookdto = Bookmapper.toDto(book);
        return bookdto;
    }

    @Override
    public List<Bookdto> getAllBooks() {

        List<Book> books = new ArrayList<>();
        books = bookRepository.findAll();
        
        List<Bookdto> bookdtoList = new ArrayList<>();

        for(Book book : books){
            bookdtoList.add(Bookmapper.toDto(book));
        }
        return bookdtoList;
    }

    @Override
    public Bookdto createBook(Bookdto bookdto) {
        Book book = bookRepository.insert(Bookmapper.toEntity(bookdto));
        return Bookmapper.toDto(book);
    }

    @Override
    public Bookdto updateBookName(Bookdto bookdto) {
        bookRepository.updateBookNameByBookId(bookdto.getBookId(), bookdto.getBookName());
        Book book = bookRepository.findBookByBookId(bookdto.getBookId());

        return Bookmapper.toDto(book);
    }

    @Override
    public void deleteBookByBookId(String bookId) {
        bookRepository.deleteBookByBookId(bookId);
        
    }
 
}
