package com.example.demo;

import java.util.List;

public record AuthorDto(String name, List<String> books) {

    static AuthorDto from(Author author) {
        return new AuthorDto(
                author.getName(),
                author.getBooks().stream().map(Book::getTitle).toList());
    }
}
