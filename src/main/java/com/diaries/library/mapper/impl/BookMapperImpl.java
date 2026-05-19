package com.diaries.library.mapper.impl;

import com.diaries.library.domain.CreateBookRequest;
import com.diaries.library.domain.UpdateBookRequest;
import com.diaries.library.domain.dto.BookDto;
import com.diaries.library.domain.dto.CreateBookRequestDto;
import com.diaries.library.domain.dto.UpdateBookRequestDto;
import com.diaries.library.domain.entity.Book;
import com.diaries.library.mapper.BookMapper;
import org.springframework.stereotype.Component;

@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public CreateBookRequest fromDtoToRequest(CreateBookRequestDto dto) {
        return new CreateBookRequest(
                dto.title(),
                dto.author(),
                dto.isbn()
        );
    }

    @Override
    public BookDto toDto(Book book) {
        if (null == book) {
            return null;
        }
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn()
        );
    }

    @Override
    public UpdateBookRequest fromDtoToRequest(UpdateBookRequestDto dto) {
        return new UpdateBookRequest(dto.title(), dto.author(), dto.isbn());
    }
}
