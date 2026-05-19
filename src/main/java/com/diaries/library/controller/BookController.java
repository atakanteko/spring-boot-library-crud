package com.diaries.library.controller;

import com.diaries.library.domain.CreateBookRequest;
import com.diaries.library.domain.UpdateBookRequest;
import com.diaries.library.domain.dto.BookDto;
import com.diaries.library.domain.dto.CreateBookRequestDto;
import com.diaries.library.domain.dto.UpdateBookRequestDto;
import com.diaries.library.domain.entity.Book;
import com.diaries.library.mapper.BookMapper;
import com.diaries.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController()
@RequestMapping(path = "/api/v1/books")
public class BookController {
    private final BookService bookService;
    private final BookMapper bookMapper;

    public BookController(BookService bookService, BookMapper bookMapper){
        this.bookService =bookService;
        this.bookMapper=bookMapper;
    }

    @PostMapping
    public ResponseEntity<BookDto> createBook(@Valid @RequestBody CreateBookRequestDto createBookRequestDto) {
        CreateBookRequest bookRequest = bookMapper.fromDtoToRequest(createBookRequestDto);
        Book book = bookService.createBook(bookRequest);
        BookDto bookDto = bookMapper.toDto(book);
        return new ResponseEntity<>(bookDto, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{bookId}")
    public ResponseEntity<BookDto> updateBook(@PathVariable UUID bookId, @Valid @RequestBody UpdateBookRequestDto updateBookRequestDto){
       UpdateBookRequest updateBookRequest = bookMapper.fromDtoToRequest(updateBookRequestDto);
       Book book = bookService.updateBook(bookId, updateBookRequest);
       BookDto bookDto = bookMapper.toDto(book);
       return ResponseEntity.ok(bookDto);
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> listBooks() {
        List<Book> bookList = bookService.listBooks();
        List<BookDto> bookDto = bookList.stream().map(bookMapper::toDto).toList();
        return ResponseEntity.ok(bookDto);
    }

    @GetMapping(path = "/{bookId}")
    public ResponseEntity<BookDto> getBook(@PathVariable UUID bookId) {
        Book book = bookService.getBook(bookId);
        BookDto bookDto = bookMapper.toDto(book);
        return ResponseEntity.ok(bookDto);
    }

    @DeleteMapping(path = "/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable UUID bookId) {
        bookService.deleteBook(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
