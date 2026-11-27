package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // GET http://localhost:8080/authors/1
    @GetMapping("/{id}")
    public AuthorDto getAuthor(@PathVariable("id") Long id) {
        return authorService.getAuthor(id);
    }
}
