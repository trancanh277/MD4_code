package com.example.md4_demo.controller;

import com.example.md4_demo.model.dto.request.BookDTO;
import com.example.md4_demo.model.dto.response.DataResponse;
import com.example.md4_demo.model.entity.Book;
import com.example.md4_demo.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping

    public ResponseEntity<DataResponse<Page<Book>>> getAllBooks(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @RequestParam(name = "searchTitle", required = false) String searchTitle,
            @RequestParam(name = "searchAuthor", required = false) String searchAuthor,
            @RequestParam(name = "searchQuantity", required = false) Integer searchQuantity
    ) {
        return bookService.getAllBook(PageRequest.of(page, size), searchTitle, searchAuthor, searchQuantity);
    }
@PostMapping("/add")
    public ResponseEntity<DataResponse<?>> addBook(@Valid @ModelAttribute BookDTO bookDTO){
        return bookService.addBook(bookDTO);

    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<DataResponse<?>> updateBook(@Valid @RequestBody BookDTO bookDTO, @PathVariable Long id) {
        return bookService.updateBook(id, bookDTO);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DataResponse<String>> deleteBook(@PathVariable Long id) {
        return bookService.deleteBook(id);
    }
    @GetMapping("/search")
    public ResponseEntity<DataResponse<Page<Book>>> searchBook(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @RequestParam(name = "title", required = false) String title,
            @RequestParam(name = "author", required = false) String author,
            @RequestParam(name = "quantity", required = false) Integer quantity
    ) {
        return bookService.getAllBook(PageRequest.of(page, size), title, author, quantity);
    }

}
