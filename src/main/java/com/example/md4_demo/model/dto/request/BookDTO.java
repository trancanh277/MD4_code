package com.example.md4_demo.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class BookDTO {
    @NotBlank(message = "title can not blank")
    private String title;
    @NotBlank(message = "author can not blank")
    private String author;
    @NotNull(message = "quantity can not null")
    private Integer quantity;
    @NotNull(message = "price can not null")
    private Double price;
    private MultipartFile imageFile;
    private boolean status = true;
}
