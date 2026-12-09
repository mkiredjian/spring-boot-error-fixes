package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // Fix 3: one projection query, then group the rows in memory.
    @Transactional(readOnly = true)
    public List<AuthorDto> getAuthors() {
        Map<String, List<String>> books = new LinkedHashMap<>();
        for (AuthorBookRow row : authorRepository.findAuthorBookRows()) {
            List<String> titles = books.computeIfAbsent(row.author(), k -> new ArrayList<>());
            if (row.title() != null) {
                titles.add(row.title());
            }
        }
        return books.entrySet().stream()
                .map(e -> new AuthorDto(e.getKey(), e.getValue()))
                .toList();
    }
}
