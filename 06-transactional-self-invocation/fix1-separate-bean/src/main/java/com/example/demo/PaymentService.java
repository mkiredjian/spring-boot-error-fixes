package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final TransferService transfers;

    public PaymentService(TransferService transfers) {
        this.transfers = transfers;
    }

    public void pay(Long from, Long to, int amount) {
        // A call to another bean goes through its proxy: the transaction starts
        transfers.transfer(from, to, amount);
    }
}
