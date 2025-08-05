package com.example.library.controllers;

import com.example.library.entities.Books;
import com.example.library.services.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;

    @GetMapping
    public List<Books> getBooks() {
        return libraryService.getAllBooks();
    }

    @PostMapping
    public Books addBook(@RequestBody Books book) {
        return libraryService.addBook(book);
    }
}