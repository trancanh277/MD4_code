package com.example.md4_demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "title", length = 100, unique = true, nullable = false)
    private String title;
    @Column(name = "author", length = 100, nullable = false)
    private String author;
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    @Column(name = "price", nullable = false)
    private double price;
    @Column(name = "image_url")
    private String image;
    @Column(name = "status", columnDefinition = "bit default 1")
    private boolean status;
}
