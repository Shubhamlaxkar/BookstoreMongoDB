package com.springproject.bookstore.mapper;

import com.springproject.bookstore.dto.Bookdto;
import com.springproject.bookstore.entity.Book;

public class Bookmapper {
    
    public static Bookdto toDto(Book book){
        
        Bookdto bookdto = new Bookdto(book.getBookId(), book.getBookName(), book.getBookPrice(), book.getBookAuthor(), book.getBookDescription());
        
        return bookdto;
    }

    public static Book toEntity(Bookdto bookdto){

        Book book = new Book(bookdto.getBookId(), bookdto.getBookName(), bookdto.getBookPrice(), bookdto.getBookAuthor(), bookdto.getBookDescription());
        
        return book;
    }
}
