package com.bookstore.dto;

import com.bookstore.model.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderStatusRequest {
    @NotNull(message = "Order status is required")
    private OrderStatus orderStatus;
}
