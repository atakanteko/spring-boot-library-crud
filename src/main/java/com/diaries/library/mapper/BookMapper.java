package com.diaries.library.mapper;

import com.diaries.library.domain.CreateBookRequest;
import com.diaries.library.domain.UpdateBookRequest;
import com.diaries.library.domain.dto.BookDto;
import com.diaries.library.domain.dto.CreateBookRequestDto;
import com.diaries.library.domain.dto.UpdateBookRequestDto;
import com.diaries.library.domain.entity.Book;

public interface BookMapper {
    CreateBookRequest fromDtoToRequest(CreateBookRequestDto dto);
    BookDto toDto(Book book);
    UpdateBookRequest fromDtoToRequest(UpdateBookRequestDto dto);
}
