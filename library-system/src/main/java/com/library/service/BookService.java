package com.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.library.model.Book;
import com.library.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    // 📚 GET ALL BOOKS
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    // ➕ ADD BOOK
    public Book saveBook(Book book) {
        return repo.save(book);
    }

    // 🔍 GET BOOK BY ID
    public Book getBookById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    // ✏️ UPDATE BOOK
    public Book updateBook(String id, Book updatedBook) {
        Book existing = getBookById(id);

        existing.setTitle(updatedBook.getTitle());
        existing.setAuthor(updatedBook.getAuthor());
        existing.setStock(updatedBook.getStock());

        return repo.save(existing);
    }

    // ❌ DELETE BOOK
    public void deleteBook(String id) {
        repo.deleteById(id);
    }

    // 📖 ISSUE BOOK (uses Book.java logic)
    public Book issueBook(String id) {
        Book book = getBookById(id);

        book.issueBook(); // ⭐ IMPORTANT (generates issueCode, updates stock, sets issued)

        return repo.save(book);
    }

    // 🔄 RETURN BOOK (uses Book.java logic)
    public Book returnBook(String id) {
        Book book = getBookById(id);

        book.returnBook(); // ⭐ IMPORTANT (generates returnCode, updates stock, resets issued)

        return repo.save(book);
    }
}