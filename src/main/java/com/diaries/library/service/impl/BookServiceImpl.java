package com.diaries.library.service.impl;

import com.diaries.library.domain.CreateBookRequest;
import com.diaries.library.domain.UpdateBookRequest;
import com.diaries.library.domain.entity.Book;
import com.diaries.library.exception.BookNotFoundException;
import com.diaries.library.repository.BookRepository;
import com.diaries.library.service.BookService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BookServiceImpl implements BookService {

    public final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    @Override
    public Book createBook(CreateBookRequest request) {
        Book book = new Book(null, request.title(), request.author(), request.isbn());
        return bookRepository.save(book);
    }

    @Override
    public Book getBook(UUID bookId) {
        return bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found!"));
    }

    @Override
    public List<Book> listBooks() {
        return bookRepository.findAll(Sort.by(Sort.Direction.ASC, "author"));
    }

    @Transactional
    @Override
    public void deleteBook(UUID bookId) {
        bookRepository.deleteById(bookId);
    }

    @Override
    public Book updateBook(UUID bookId, UpdateBookRequest request) {
        Book existingBook = bookRepository.findById(bookId).orElseThrow(()-> new BookNotFoundException(bookId));
        existingBook.setTitle(request.title());
        existingBook.setAuthor(request.author());
        existingBook.setIsbn(request.isbn());

        return bookRepository.save(existingBook);
    }
}
