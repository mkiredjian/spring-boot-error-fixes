package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Fix 2: the method both services needed lives here. This class needs neither of them,
// so Spring creates it first, then PaymentService, then OrderService.
@Service
public class OrderStatusService {

    private final Map<Long, String> statuses = new ConcurrentHashMap<>();

    public void markNew(Long id) {
        statuses.put(id, "NEW");
    }

    public void markPaid(Long id) {
        statuses.put(id, "PAID");
    }

    public String getStatus(Long id) {
        return statuses.getOrDefault(id, "UNKNOWN");
    }
}
