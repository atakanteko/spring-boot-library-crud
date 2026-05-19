package com.diaries.library.service;

import com.diaries.library.domain.CreateBookRequest;
import com.diaries.library.domain.UpdateBookRequest;
import com.diaries.library.domain.entity.Book;

import java.util.List;
import java.util.UUID;

public interface BookService {
    Book createBook(CreateBookRequest request);
    Book getBook(UUID bookId);
    List<Book> listBooks();
    void deleteBook(UUID bookId);
    Book updateBook(UUID bookId, UpdateBookRequest request);
}
