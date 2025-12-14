package com.springproject.bookstore.service;

import java.util.List;

import com.springproject.bookstore.dto.Bookdto;

public interface BookService {
    
    public Bookdto getBook(String bookId);
    public List<Bookdto> getAllBooks();
    public Bookdto createBook(Bookdto bookdto);
    public Bookdto updateBookName(Bookdto bookdto);
    public void deleteBookByBookId(String bookId);
}
