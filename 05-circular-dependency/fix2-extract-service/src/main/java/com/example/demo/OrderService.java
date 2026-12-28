package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final PaymentService payments;
    private final OrderStatusService status;

    public OrderService(PaymentService payments, OrderStatusService status) {
        this.payments = payments;
        this.status = status;
    }

    public void checkout(Long id) {
        status.markNew(id);
        payments.pay(id);
    }
}
