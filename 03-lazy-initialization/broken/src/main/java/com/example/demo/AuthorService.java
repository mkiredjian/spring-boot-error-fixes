package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // BROKEN on purpose.
    // findById() runs in its own short transaction. When it returns, the session is closed,
    // so author.getBooks() is an uninitialized proxy -> LazyInitializationException.
    public AuthorDto getAuthor(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return AuthorDto.from(author); // touches author.getBooks() -> boom
    }
}
