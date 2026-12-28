package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final OrderService orders;

    // Still needs OrderService: the cycle is hidden, not gone.
    public PaymentService(OrderService orders) {
        this.orders = orders;
    }

    public void pay(Long id) {
        // charge the card here ...
        orders.markPaid(id);
    }
}
