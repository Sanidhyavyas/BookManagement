package com.book.dao;

import java.util.List;
import com.book.entity.Book;

public interface BookDAO {

    void addBook(Book book);

    List<Book> getAllBooks();

    Book getBookById(int id);

    void updateBook(Book book);

    void deleteBook(int id);
}