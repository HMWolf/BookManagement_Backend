package com.example.practice_2.Controller;

import com.example.practice_2.Entity.Book;
import com.example.practice_2.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.List;

@RestController
@RequestMapping("/api/Books")
//allow react to connect
@CrossOrigin(origins ="http://localhost:5173")
public class BookController {
    private final BookService bookService;
    @Autowired
    public BookController (BookService bookService){
        this.bookService=bookService;
    }
    //Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBook();
    }
    //Get one book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Integer id) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            return ResponseEntity.ok(book);
        }
        return ResponseEntity.notFound().build();
    }
    //Add book
    @PostMapping("/addbook")
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }
    //update book
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer id, @RequestBody Book book){
        Book existingBook =bookService.getBookById(id);
        book.setId(id);
        return ResponseEntity.ok(bookService.addBook(book));
    }
    //Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();

    }
}