package com.bank.account_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;
    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }
    public Double getBalance(Long id) {
        return getAccount(id).getBalance();
    }

    public void debit(Long id, Double amount) {
        Account acc = getAccount(id);

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }

        acc.setBalance(acc.getBalance() - amount);
        accountRepository.save(acc);
    }

    public void credit(Long id, Double amount) {
        Account acc = getAccount(id);
        acc.setBalance(acc.getBalance() + amount);
        accountRepository.save(acc);
    }

}
