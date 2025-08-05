package com.example.library.services;

import com.example.library.entities.Books;
import com.example.library.repositories.BooksRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryService {

    private final BooksRepository booksRepository;

    public List<Books> getAllBooks() {
        return booksRepository.findAll();
    }

    public Books addBook(Books book) {
        return booksRepository.save(book);
    }
}