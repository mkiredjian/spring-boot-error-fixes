package com.example.demo;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Fix 1: load authors AND their books in ONE query (LEFT JOIN).
    // Same as: select a from Author a left join fetch a.books
    @Override
    @EntityGraph(attributePaths = "books")
    List<Author> findAll();
}
