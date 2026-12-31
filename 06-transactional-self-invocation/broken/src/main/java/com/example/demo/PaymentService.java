package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final AccountRepository accounts;

    public PaymentService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    public void pay(Long from, Long to, int amount) {
        // Same as this.transfer(...): the call never goes through the Spring proxy
        transfer(from, to, amount);
    }

    @Transactional
    public void transfer(Long from, Long to, int amount) {
        log.info("Transaction active? {}", TransactionSynchronizationManager.isActualTransactionActive());

        Account sender = find(from);
        sender.withdraw(amount);
        accounts.save(sender);

        Account receiver = find(to);    // throws when the account does not exist
        receiver.deposit(amount);
        accounts.save(receiver);
    }

    private Account find(Long id) {
        return accounts.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }
}
