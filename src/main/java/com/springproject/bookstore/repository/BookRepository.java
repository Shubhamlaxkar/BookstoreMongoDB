package com.springproject.bookstore.repository;

import org.springframework.data.mongodb.repository.DeleteQuery;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import com.springproject.bookstore.entity.Book;

public interface BookRepository extends MongoRepository<Book, String> {
    
    @Query("{bookId : '?0'}")
    Book findBookByBookId(String bookId);

    @Query(value = "{'bookId' : { $eq : ?0 }}")
    @Update(pipeline = {"{'$set' : {'bookName' : ?1}}"})
    void updateBookNameByBookId(String bookId, String bookName);

    @DeleteQuery
    void deleteBookByBookId(String bookId);
}
