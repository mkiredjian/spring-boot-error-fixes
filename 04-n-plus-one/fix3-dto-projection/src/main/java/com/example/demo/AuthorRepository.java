package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Fix 3: select only the two columns the API returns - no entities, no lazy loading.
    @Query("""
            select new com.example.demo.AuthorBookRow(a.name, b.title)
            from Author a left join a.books b
            order by a.id, b.id
            """)
    List<AuthorBookRow> findAuthorBookRows();
}
