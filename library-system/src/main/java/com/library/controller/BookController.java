package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin("*")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // ➕ ADD BOOK
    @PostMapping("/add")
    public Book addBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    // 📚 GET ALL BOOKS
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // 🔍 GET SINGLE BOOK
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable String id) {
        return bookService.getBookById(id);
    }

    // ✏️ UPDATE BOOK
    @PutMapping("/update/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // ❌ DELETE BOOK
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable String id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Deleted Successfully");
    }

    // 📖 ISSUE BOOK
    @PostMapping("/issue")
    public Book issueBook(@RequestParam String id) {
        return bookService.issueBook(id);
    }

    // 🔄 RETURN BOOK
    @PostMapping("/return")
    public Book returnBook(@RequestParam String id) {
        return bookService.returnBook(id);
    }
}