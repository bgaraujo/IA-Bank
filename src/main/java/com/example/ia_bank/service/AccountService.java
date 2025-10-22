package com.example.ia_bank.service;

import com.example.ia_bank.model.Account;
import com.example.ia_bank.model.User;
import com.example.ia_bank.repository.AccountRepository;
import com.example.ia_bank.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountService(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public Optional<BigDecimal> getBalance() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent()) {
            Optional<Account> account = accountRepository.findByUserId(user.get().getId());
            return account.map(Account::getBalance);
        }
        return Optional.empty();
    }
}
