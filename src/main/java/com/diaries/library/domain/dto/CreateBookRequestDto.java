package com.diaries.library.domain.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record CreateBookRequestDto(
        @NotBlank(message = ERROR_MESSAGE_TITLE_LENGTH)
        @Length(max = 255, message = ERROR_MESSAGE_TITLE_LENGTH)
        String title,
        @Length(max = 100, message = ERROR_MESSAGE_AUTHOR_LENGTH)
        @Nullable
        String author,
        @NotNull(message = ERROR_MESSAGE_ISBN)
        String isbn
) {
    private static final String ERROR_MESSAGE_TITLE_LENGTH =
            "Title must be between 1 and 255 characters";
    private static final String ERROR_MESSAGE_AUTHOR_LENGTH =
            "Author must be less than 100 characters";
    private static final String ERROR_MESSAGE_ISBN =
            "Isbn must be provided";
}
