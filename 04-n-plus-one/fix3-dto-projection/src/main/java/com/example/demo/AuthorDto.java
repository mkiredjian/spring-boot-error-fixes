package com.example.demo;

import java.util.List;

public record AuthorDto(String name, List<String> books) {
}
