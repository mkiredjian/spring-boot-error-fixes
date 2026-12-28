package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orders;

    public OrderController(OrderService orders) {
        this.orders = orders;
    }

    // POST http://localhost:8080/orders/1/checkout
    @PostMapping("/{id}/checkout")
    public OrderDto checkout(@PathVariable Long id) {
        orders.checkout(id);
        return getOrder(id);
    }

    // GET http://localhost:8080/orders/1
    @GetMapping("/{id}")
    public OrderDto getOrder(@PathVariable Long id) {
        return new OrderDto(id, orders.getStatus(id));
    }
}
