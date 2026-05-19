package com.diaries.library.domain;

public record UpdateBookRequest(
        String title,
        String author,
        String isbn
) {}
