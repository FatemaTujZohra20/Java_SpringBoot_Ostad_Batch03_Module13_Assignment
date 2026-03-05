package com.book01.BookLibraryManagement.controller;

import com.book01.BookLibraryManagement.dto.PublicationSummary;
import com.book01.BookLibraryManagement.entity.Book;
import com.book01.BookLibraryManagement.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    
    private final BookService bookService;
    
    // 1. POST - Add a new book (Triggers @ValidYear and @NotBlank)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@Valid @RequestBody Book book) {
        return bookService.addBook(book);
    }
    
    // 2. GET - All books
    @GetMapping
    public List<Book> getAllBooks () {
        return bookService.getAllBooks();
    }
    
    // 3. GET - Specific book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        // For this project without a Global Handler, we use a local try-catch or return check
        try {
            return ResponseEntity.ok(bookService.getBookById(id));
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
    
    // 4. PUT - Update a book
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @Valid @RequestBody Book bookDetails) {
        try {
            return ResponseEntity.ok(bookService.updateBook(id, bookDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // 5. DELETE - Remove a book
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
    // 6. GET - Find all books by a specific author
    @GetMapping("/author/{authorName}")
    public List<Book> getBooksByAuthor(@PathVariable String authorName) {
        return bookService.getBooksByAuthor(authorName);
    }
    
    // 7. GET - Find all books in a specific genre
    @GetMapping("/genre/{genre}")
    public List<Book> getBooksByGenre(@PathVariable String genre) {
        return bookService.getBooksByGenre(genre);
    }
    
    // 8. GET - Get all books by publication
    @GetMapping("/publication/{publication}")
    public List<Book> getBooksByPublication(@PathVariable String publication) {
        return bookService.getBooksByPublication(publication);
    }
    
    /**
     * Requirement #9: Publication Summary (Task 9)
     * Returns: Total books and sum of available copies for a publisher.
     */
    @GetMapping("/publication/{publication}/summary")
    public ResponseEntity<PublicationSummary> getPublicationSummary(@PathVariable String publication) {
        PublicationSummary summary = bookService.getSummaryByPublication(publication);
        return ResponseEntity.ok(summary);
    }
    
    /**
     * Requirement #10: Total Count by Genre (Task 10)
     * Returns a numeric count of books in a specific category.
     */
    @GetMapping("/genre/{genre}/total")
    public ResponseEntity<Long> getTotalByGenre(@PathVariable String genre) {
        try {
            return ResponseEntity.ok(bookService.getTotalBooksByGenre(genre));
        } catch (RuntimeException e) {
            // Returns 400 Bad Request if the Genre String doesn't match the Enum
            return ResponseEntity.badRequest().build();
        }
    }
}
