package com.book.api.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;

public class BookDto {

    private Long isbn;

    @NotBlank(message = "This field is required!")
    private String title;

    @NotBlank(message = "This field is required!")
    private String author;

    @NotBlank(message = "This field is required!")
    private String description;

    @NotBlank(message = "This field is required!")
    private String category;

    @NotBlank(message = "This field is required!")
    private Double price;

    @NotBlank(message = "This field is required!")
    private Integer quantity;

    private String bookCover;

    private String bookCoverUrl;
}
