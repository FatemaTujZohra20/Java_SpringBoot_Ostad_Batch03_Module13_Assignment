package com.book01.BookLibraryManagement.repository;

import com.book01.BookLibraryManagement.dto.PublicationSummary;
import com.book01.BookLibraryManagement.entity.Book;
import com.book01.BookLibraryManagement.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    
    // --- DERIVED QUERIES (Spring Data JPA automatically implements these) ---
    
    List<Book> findByAuthorIgnoreCase(String author);
    
    List<Book> findByGenre(Genre genre);
    
    List<Book> findByPublicationIgnoreCase(String publication);
    
    long countByGenre(Genre genre);
    
    // --- JPQL QUERIES (Custom queries using Entity names) ---
    
    // Example of JPQL for Requirement #9: Calculating summary directly in DB
    @Query("SELECT new com.book01.BookLibraryManagement.dto.PublicationSummary(" +
            "b.publication, COUNT(b), SUM(b.availableCopies)) " +
            "FROM Book b WHERE LOWER(b.publication) = LOWER(:publication) " +
            "GROUP BY b.publication")
    PublicationSummary getSummaryByPublicationJPQL(@Param("publication") String publication);
}
