package com.example.demo;

// One row of the projection query: author name + one book title.
public record AuthorBookRow(String author, String title) {
}
