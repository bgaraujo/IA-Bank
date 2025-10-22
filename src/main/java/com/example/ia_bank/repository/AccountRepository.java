package com.example.ia_bank.repository;

import com.example.ia_bank.model.Account;
import com.example.ia_bank.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByUser(User user);

    Optional<Account> findByUserId(Long userId);
}
