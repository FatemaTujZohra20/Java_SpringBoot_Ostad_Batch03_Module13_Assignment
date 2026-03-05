package com.book01.BookLibraryManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PublicationSummary {
    private String publication;
    private Long bookCount;       // Must be Long (for COUNT)
    private Long totalCopies;     // Must be Long (for SUM of integers)
    
    // Manual constructor to ensure matching types
    public PublicationSummary(String publication, Long bookCount, Long totalCopies) {
        this.publication = publication;
        this.bookCount = bookCount;
        this.totalCopies = totalCopies;
    }
}