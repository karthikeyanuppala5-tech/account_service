package com.bank.account_service;

import com.bank.account_service.Account;
import com.bank.account_service.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private AccountService accountService;

    @PostMapping("/create")
    public Account createAccount(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    @PostMapping("/create-many")
    public List<Account> createMultipleAccounts(@RequestBody List<Account> accounts) {
        return accountRepository.saveAll(accounts);
    }

    @GetMapping("/all")
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountService.getAccount(id);
    }

    @GetMapping("/balance/{id}")
    public Double getBalance(@PathVariable Long id) {
        return accountService.getBalance(id);
    }

    @PostMapping("/debit")
    public void debit(@RequestParam Long accountId,
                      @RequestParam Double amount) {
        accountService.debit(accountId, amount);
    }

    @PostMapping("/credit")
    public void credit(@RequestParam Long accountId,
                       @RequestParam Double amount) {
        accountService.credit(accountId, amount);

    }
}




