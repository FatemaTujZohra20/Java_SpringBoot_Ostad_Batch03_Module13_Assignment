package com.book01.BookLibraryManagement.service;

import com.book01.BookLibraryManagement.dto.PublicationSummary;
import com.book01.BookLibraryManagement.entity.Book;
import com.book01.BookLibraryManagement.entity.Genre;
import com.book01.BookLibraryManagement.repository.BookRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    
    private final BookRepository bookRepository;
    
    // 1. Add a new book
    public Book addBook (Book book) {
        return bookRepository.save(book);
    }
    
    // 2. Get all books
    public List<Book> getAllBooks () {
        return  bookRepository.findAll();
    }
    
    // 3. Get specific book by ID
    public Book getBookById (Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }
    
    // 4. Update a book
    public Book updateBook (Long id, Book details) {
        Book existingBook = getBookById(id);  // Reuses getBookById logic
        
        existingBook.setTitle(details.getTitle());
        existingBook.setAuthor(details.getAuthor());
        existingBook.setPublication(details.getPublication());
        existingBook.setPublicationYear(details.getPublicationYear());
        existingBook.setAvailableCopies(details.getAvailableCopies());
        existingBook.setGenre(details.getGenre());
        
        return bookRepository.save(existingBook);
    }
    
    // 5. Delete a book
    public void deleteBook (Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Cannot delete. Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
    
    // 6. Find by Author (Using Derived Query instead of Stream)
    public List<Book> getBooksByAuthor(String authorName) {
        return bookRepository.findByAuthorIgnoreCase(authorName);
    }
    
    // 7. Find by Genre (Using Derived Query)
    public List<Book> getBooksByGenre(String genreStr) {
        Genre genre = Genre.valueOf(genreStr.toUpperCase());
        return bookRepository.findByGenre(genre);
    }
    
    // 8. Find by Publication (Using Derived Query)
    public List<Book> getBooksByPublication(String publication) {
        return bookRepository.findByPublicationIgnoreCase(publication);
    }
    
    // 9. Publication Summary (Using JPQL for massive performance boost)
    public PublicationSummary getSummaryByPublication(String publication) {
        // This calls the JPQL @Query we defined in the Repository
        PublicationSummary summary = bookRepository.getSummaryByPublicationJPQL(publication);
        
        // Handle case where no books exist for that publication
        return (summary != null) ? summary : new PublicationSummary(publication, 0L, 0L);
    }
    
    // 10. Total Count by Genre (Using Derived Query)
    public Long getTotalBooksByGenre(String genreStr) {
        try {
            Genre genre = Genre.valueOf(genreStr.toUpperCase());
            return bookRepository.countByGenre(genre);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid Genre: " + genreStr);
        }
    }
}
