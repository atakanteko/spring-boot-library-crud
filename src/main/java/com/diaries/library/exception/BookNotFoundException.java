package com.diaries.library.exception;

import java.util.UUID;

public class BookNotFoundException extends RuntimeException{
    public static final String ERROR_MESSAGE = "Book with ID '%s' does not exist";
    private final UUID id;

    public BookNotFoundException(UUID id) {
        super(String.format(ERROR_MESSAGE, id));
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}
