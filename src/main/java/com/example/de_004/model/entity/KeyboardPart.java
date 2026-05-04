package com.example.de_004.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class KeyboardPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ten linh kien khong duoc de trong")
    @Size(min = 5, max = 150, message = "Ten linh kien tu 5 den 150 ky tu")
    private String partName;
    @NotBlank(message = "Hang san xuat khong duoc de trong")
    private String manufacturer;
    private Double price;
    @NotNull(message = "Ngay ra mat khong duoc de trong")
    @PastOrPresent(message = "Khong duoc la ngay trong tuong lai")
    private LocalDate releaseDate;
    private String partImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ComponentCategory category;
    private boolean inStock;
}
