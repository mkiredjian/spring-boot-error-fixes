package com.example.demo;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {

    private final Map<Long, String> statuses = new ConcurrentHashMap<>();
    private final PaymentService payments;

    // Fix 1: Spring injects a proxy now and looks up the real PaymentService on first use.
    // The app starts, but the two classes still depend on each other.
    public OrderService(@Lazy PaymentService payments) {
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
