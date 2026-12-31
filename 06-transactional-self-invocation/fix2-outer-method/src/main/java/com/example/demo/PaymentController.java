package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private final PaymentService payments;
    private final AccountRepository accounts;

    public PaymentController(PaymentService payments, AccountRepository accounts) {
        this.payments = payments;
        this.accounts = accounts;
    }

    // POST http://localhost:8080/pay?from=1&to=99&amount=100  (account 99 does not exist)
    @PostMapping("/pay")
    public void pay(@RequestParam Long from, @RequestParam Long to, @RequestParam int amount) {
        payments.pay(from, to, amount);
    }

    // GET http://localhost:8080/accounts/1
    @GetMapping("/accounts/{id}")
    public Account account(@PathVariable Long id) {
        return accounts.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }
}
