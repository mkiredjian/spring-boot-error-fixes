package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Fix 1: load the author AND its books in one SQL query (LEFT JOIN),
    // so nothing is left lazy when the transaction closes.
    @Query("select a from Author a left join fetch a.books where a.id = :id")
    Optional<Author> findWithBooksById(@Param("id") Long id);
}
