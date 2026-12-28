package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final OrderService orders;

    // ... and PaymentService needs OrderService. Neither can be created first.
    public PaymentService(OrderService orders) {
        this.orders = orders;
    }

    public void pay(Long id) {
        // charge the card here ...
        orders.markPaid(id);
    }
}
