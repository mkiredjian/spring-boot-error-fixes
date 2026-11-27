package com.example.demo;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Fix 2: same result as JOIN FETCH, declared with an annotation instead of JPQL.
    // Spring Data derives the query from the method name; "WithBooks" is just a label.
    @EntityGraph(attributePaths = "books")
    Optional<Author> findWithBooksById(Long id);
}
