package com.book01.BookLibraryManagement.entity;

import com.book01.BookLibraryManagement.validator.ValidYear;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Book title is required")
    @Size(max = 200, message = "Title cannot exceed 200 characters")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Author name is required")
    @Column(nullable = false)
    private String author;
    
    @NotBlank(message = "Publication name is required")
    @Column(nullable = false)
    private String publication;
    
    /**
     * Using our custom validator package to ensure the year
     * is realistic and not in the future.
     */
    @NotNull(message = "Publication year is required")
    @ValidYear
    @Column(name = "publication_year")
    private Integer publicationYear;
    
    @NotNull(message = "Available copies count is required")
    @PositiveOrZero(message = "Available copies cannot be negative")
    @Column(name = "available_copies")
    private Integer availableCopies;
    
    /**
     * EnumType.STRING: Ensures the database stores "SCIENCE_FICTION"
     * rather than an index (0, 1, 2), making the DB human-readable.
     */
    @NotNull(message = "Genre is required")
    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Genre genre;
    
    /**
     * DOMAIN LOGIC:
     * Instead of putting this in a Service, we ask the Enum for its
     * specific behavior. This is the "Advanced Enum" pattern in action.
     * * @return int representing allowed borrowing days for this book.
     */
    public int getLoanPeriod() {
        return (genre != null) ? genre.getDefaultLoanPeriodDays() : 14;
    }
}
