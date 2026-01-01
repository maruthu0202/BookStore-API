package com.bookstore.service;

import com.bookstore.dto.OrderItemRequest;
import com.bookstore.dto.OrderRequest;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.model.*;
import com.bookstore.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final BookService bookService;
    private final UserService userService;
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Page<Order> getAllOrdersPaginated(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }
    
    public Page<Order> getOrdersByUserId(Long userId, Pageable pageable) {
        return orderRepository.findByUserId(userId, pageable);
    }
    
    public Order createOrder(OrderRequest orderRequest, String userEmail) {
        User user = userService.findByEmail(userEmail);
        
        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;
        
        for (OrderItemRequest itemRequest : orderRequest.getItems()) {
            Book book = bookService.getBookById(itemRequest.getBookId());
            
            if (book.getStockQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Insufficient stock for book: " + book.getTitle());
            }
            
            double subtotal = book.getPrice() * itemRequest.getQuantity();
            OrderItem orderItem = new OrderItem(
                book.getId(),
                book.getTitle(),
                itemRequest.getQuantity(),
                book.getPrice(),
                subtotal
            );
            
            orderItems.add(orderItem);
            totalAmount += subtotal;
            
            book.setStockQuantity(book.getStockQuantity() - itemRequest.getQuantity());
            bookService.updateBook(book.getId(), book);
        }
        
        Order order = new Order();
        order.setUserId(user.getId());
        order.setCustomerName(user.getName());
        order.setCustomerEmail(user.getEmail());
        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setPaymentStatus(PaymentStatus.PENDING);
        
        return orderRepository.save(order);
    }
    
    public Order updateOrderStatus(Long id, OrderStatus status) {
        Order order = getOrderById(id);
        order.setOrderStatus(status);
        return orderRepository.save(order);
    }
}
