package com.edstem.library_management.contract;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
    private String title;
    private LocalDate publishedDate;
    private Long authorId;
}
