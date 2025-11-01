package com.edstem.library_management.controller;

import com.edstem.library_management.contract.BookDto;
import com.edstem.library_management.contract.BookResponseDto;
import com.edstem.library_management.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final LibraryService libraryService;

    @PostMapping
    public BookResponseDto createBook(@RequestBody BookDto bookDto) {
        return libraryService.createBook(bookDto);
    }

    @GetMapping
    public List<BookResponseDto> getAllBooks() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookResponseDto getBookById(@PathVariable Long id) {
        return libraryService.getBookById(id);
    }

    @PutMapping("/{id}")
    public BookResponseDto updateBook(@PathVariable Long id, @RequestBody BookDto bookDto) {
        return libraryService.updateBook(id, bookDto);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        libraryService.deleteBook(id);
    }

    @GetMapping("/search")
    public List<BookResponseDto> searchBooksByTitle(@RequestParam String title) {
        return libraryService.searchBooksByTitle(title);
    }

    @GetMapping("/author/{authorId}")
    public List<BookResponseDto> getBooksByAuthor(@PathVariable Long authorId) {
        return libraryService.getBooksByAuthorId(authorId);
    }
}