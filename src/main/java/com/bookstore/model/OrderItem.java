package com.bookstore.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class OrderItem {
    private Long bookId;
    private String bookTitle;
    private Integer quantity;
    private Double price;
    private Double subtotal;
}
