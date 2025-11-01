package com.edstem.library_management.contract;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDto {
    private Long id;
    private String title;
    private LocalDate publishedDate;
    private AuthorDto author;
}
