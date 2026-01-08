package com.example.md4_demo.service;

import com.example.md4_demo.model.dto.request.BookDTO;
import com.example.md4_demo.model.dto.response.DataResponse;
import com.example.md4_demo.model.entity.Book;
import com.example.md4_demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    @Autowired
    private CloudinaryService cloudinaryService;
    @Autowired
    private BookRepository bookRepository;

public ResponseEntity<DataResponse<Page<Book>>> getAllBook(Pageable pageable, String searchTitle, String searchAuthor, Integer searchQuantity) {
    Page<Book> bookPage = bookRepository.findBookByTitleOrAuthorAndQuantity(searchTitle, searchAuthor, searchQuantity, pageable);
    DataResponse<Page<Book>> dataResponse = DataResponse
            .<Page<Book>>builder()
            .data(bookPage)
            .message("Get all books successfully")
            .status(200)
            .build();
    return ResponseEntity.ok(dataResponse);
}
public ResponseEntity<DataResponse<?>> addBook(BookDTO bookDTO){
Book book = convertBookDTOToBook(bookDTO);
String urlImage = cloudinaryService.upload(bookDTO.getImageFile());
book.setImage(urlImage);
Book newBook = bookRepository.save(book);
DataResponse<Book> dataResponse = DataResponse
        .<Book>builder()
        .data(newBook)
        .message("Add book successfully")
        .status(201)
        .build();
return ResponseEntity.status(201).body(dataResponse);
}
public Book findById(Long id){
    return bookRepository.findById(id).orElseThrow(()-> new RuntimeException("Book not found with id: " + id));
}
public ResponseEntity<DataResponse<?>> updateBook(Long id, BookDTO bookDTO) {
    Book oldBook = findById(id);
    if (bookDTO != null) {
        Book book = convertBookDTOToBook(bookDTO);
        book.setId(oldBook.getId());
        if (bookDTO.getImageFile() != null && !bookDTO.getImageFile().isEmpty()) {
            String urlImage = cloudinaryService.upload(bookDTO.getImageFile());
            book.setImage(urlImage);
        } else {
            book.setImage(oldBook.getImage());
        }
        try {
            Book updateBook = bookRepository.save(book);
            DataResponse<Book> dataResponse = DataResponse
                    .<Book>builder()
                    .data(updateBook)
                    .message("Update book successfully")
                    .status(200)
                    .build();
            return new ResponseEntity<>(dataResponse, HttpStatus.OK);
        } catch (Exception e) {
            DataResponse<String> dataResponse = DataResponse
                    .<String>builder()
                    .data("Internal server error")
                    .message("Update book failed")
                    .status(500)
                    .build();
            return new ResponseEntity<>(dataResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    DataResponse<String> dataResponse = DataResponse
            .<String>builder()
            .data("Book not found with id: " + id)
            .message("Book not found")
            .status(404)
            .build();
    return new ResponseEntity<>(dataResponse, HttpStatus.NOT_FOUND);
}
public ResponseEntity<DataResponse<String>> deleteBook(Long id){
    Book book = findById(id);
    if(book != null){
        try {
            bookRepository.delete(book);
            DataResponse<String> dataResponse = DataResponse
                    .<String>builder()
                    .data("Delete book successfully")
                    .message("Delete book successfully")
                    .status(200)
                    .build();
            return new ResponseEntity<>(dataResponse, HttpStatus.OK);
        }catch (Exception e){
            return ResponseEntity.status(500).body(
                    DataResponse
                            .<String>builder()
                            .data("Internal server error")
                            .message("Delete book failed")
                            .status(404)
                            .build()
            );
        }
    }else {
        DataResponse<String> dataResponse = DataResponse
                .<String>builder()
                .data("Book not found with id: " + id)
                .message("Book not found")
                .status(404)
                .build();
        return new ResponseEntity<>(dataResponse, HttpStatus.NOT_FOUND);
    }
}


public Book convertBookDTOToBook(BookDTO bookDTO){
    String imageUrl = null;
    if (bookDTO.getImageFile() != null && !bookDTO.getImageFile().isEmpty()) {
        imageUrl = cloudinaryService.upload(bookDTO.getImageFile());
    }
    return Book.builder()
            .title(bookDTO.getTitle())
            .author(bookDTO.getAuthor())
            .quantity(bookDTO.getQuantity())
            .price(bookDTO.getPrice())
            .image(imageUrl)
            .status(bookDTO.isStatus())
            .build();
}
}
