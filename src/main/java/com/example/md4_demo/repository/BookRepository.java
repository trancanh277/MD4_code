package com.example.md4_demo.repository;

import com.example.md4_demo.model.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("select b from Book  b where " +
            "(:title is null or b.title like %:title%) and" +
            "(:author is null or b.author like %:author%)and" +
            "(:quantity is null or b.quantity >= :quantity)")
    Page<Book> findBookByTitleOrAuthorAndQuantity(
            @Param("title") String title,
            @Param("author") String author,
            @Param("quantity") Integer quantity,
            Pageable pageable
    );
}
