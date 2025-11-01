package com.edstem.library_management.service;

import com.edstem.library_management.contract.AuthorDto;
import com.edstem.library_management.contract.BookDto;
import com.edstem.library_management.contract.BookResponseDto;
import com.edstem.library_management.mapper.AuthorMapper;
import com.edstem.library_management.mapper.BookMapper;
import com.edstem.library_management.model.Author;
import com.edstem.library_management.model.Book;
import com.edstem.library_management.repository.AuthorRepository;
import com.edstem.library_management.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final AuthorMapper authorMapper;
    private final BookMapper bookMapper;

    public AuthorDto createAuthor(AuthorDto authorDto) {
        Author author = authorMapper.toEntity(authorDto);
        author = authorRepository.save(author);
        return authorMapper.toDto(author);
    }

    public List<AuthorDto> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        List<AuthorDto> authorDtos = new ArrayList<>();
        for (Author author : authors) {
            authorDtos.add(authorMapper.toDto(author));
        }
        return authorDtos;
    }

    public AuthorDto getAuthorById(Long id) {
        Author author = authorRepository.findById(id).orElse(null);
        if (author == null) {
            return null;
        }
        return authorMapper.toDto(author);
    }

    public AuthorDto updateAuthor(Long id, AuthorDto authorDto) {
        Author author = authorRepository.findById(id).orElse(null);
        if (author == null) {
            return null;
        }
        author.setName(authorDto.getName());
        author = authorRepository.save(author);
        return authorMapper.toDto(author);
    }

    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

    public BookResponseDto createBook(BookDto bookDto) {
        Author author = authorRepository.findById(bookDto.getAuthorId()).orElse(null);
        if (author == null) {
            return null;
        }
        Book book = bookMapper.toEntity(bookDto, author);
        book = bookRepository.save(book);
        return bookMapper.toDto(book);
    }

    public List<BookResponseDto> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        List<BookResponseDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            bookDtos.add(bookMapper.toDto(book));
        }
        return bookDtos;
    }

    public BookResponseDto getBookById(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return null;
        }
        return bookMapper.toDto(book);
    }

    public BookResponseDto updateBook(Long id, BookDto bookDto) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return null;
        }
        Author author = authorRepository.findById(bookDto.getAuthorId()).orElse(null);
        if (author == null) {
            return null;
        }
        book.setTitle(bookDto.getTitle());
        book.setPublishedDate(bookDto.getPublishedDate());
        book.setAuthor(author);
        book = bookRepository.save(book);
        return bookMapper.toDto(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<BookResponseDto> searchBooksByTitle(String title) {
        List<Book> books = bookRepository.findByTitleContainingIgnoreCase(title);
        List<BookResponseDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            bookDtos.add(bookMapper.toDto(book));
        }
        return bookDtos;
    }

    public List<BookResponseDto> getBooksByAuthorId(Long authorId) {
        List<Book> books = bookRepository.findByAuthorId(authorId);
        List<BookResponseDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            bookDtos.add(bookMapper.toDto(book));
        }
        return bookDtos;
    }
}
