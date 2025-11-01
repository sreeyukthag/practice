package com.edstem.library_management.mapper;

import com.edstem.library_management.contract.BookDto;
import com.edstem.library_management.contract.BookResponseDto;
import com.edstem.library_management.model.Author;
import com.edstem.library_management.model.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final AuthorMapper authorMapper;

    public Book toEntity(BookDto dto, Author author) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setPublishedDate(dto.getPublishedDate());
        book.setAuthor(author);
        return book;
    }

    public BookResponseDto toDto(Book book) {
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setPublishedDate(book.getPublishedDate());
        dto.setAuthor(authorMapper.toDto(book.getAuthor()));
        return dto;
    }
}
