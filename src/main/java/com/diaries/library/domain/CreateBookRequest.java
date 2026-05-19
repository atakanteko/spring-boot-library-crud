package com.diaries.library.domain;

public record CreateBookRequest(
        String title,
        String author,
        String isbn
) {}
