package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final OrderStatusService status;

    // Was: OrderService. PaymentService only ever needed markPaid().
    public PaymentService(OrderStatusService status) {
        this.status = status;
    }

    public void pay(Long id) {
        // charge the card here ...
        status.markPaid(id);
    }
}
