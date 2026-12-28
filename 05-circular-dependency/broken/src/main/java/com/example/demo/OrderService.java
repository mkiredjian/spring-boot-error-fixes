package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {

    private final Map<Long, String> statuses = new ConcurrentHashMap<>();
    private final PaymentService payments;

    // OrderService needs PaymentService ...
    public OrderService(PaymentService payments) {
        this.payments = payments;
    }

    public void checkout(Long id) {
        statuses.put(id, "NEW");
        payments.pay(id);
    }

    public void markPaid(Long id) {
        statuses.put(id, "PAID");
    }

    public String getStatus(Long id) {
        return statuses.getOrDefault(id, "UNKNOWN");
    }
}
