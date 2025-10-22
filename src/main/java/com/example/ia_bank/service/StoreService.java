package com.example.ia_bank.service;

import com.example.ia_bank.model.Account;
import com.example.ia_bank.model.Store;
import com.example.ia_bank.model.User;
import com.example.ia_bank.repository.AccountRepository;
import com.example.ia_bank.repository.StoreRepository;
import com.example.ia_bank.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class StoreService {

    private final StoreRepository storeRepository;
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public StoreService(StoreRepository storeRepository, AccountRepository accountRepository, UserRepository userRepository) {
        this.storeRepository = storeRepository;
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public List<Store> getAllStores() {
        return storeRepository.findAll();
    }

    public Optional<Store> getStoreById(Long id) {
        return storeRepository.findById(id);
    }

    public Store createStore(Store store) {
        Account account = accountRepository.findById(store.getUser().getId()).orElseThrow(RuntimeException::new);
        User user = userRepository.findById(store.getUser().getId()).orElseThrow(RuntimeException::new);
        store.setUser(user);
        store.setAccount(account);
        return storeRepository.save(store);
    }

    public Optional<Store> updateStore(Long id, Store storeDetails) {
        return storeRepository.findById(id)
                .map(s -> {
                    s.setName(storeDetails.getName());
                    s.setCnpj(storeDetails.getCnpj());
                    s.setUser(userRepository.findById(storeDetails.getUser().getId()).orElseThrow(RuntimeException::new));
                    s.setAccount(accountRepository.findById(storeDetails.getAccount().getId()).orElseThrow(RuntimeException::new));
                    return storeRepository.save(s);
                });
    }

    public boolean deleteStore(Long id) {
        return storeRepository.findById(id)
                .map(store -> {
                    storeRepository.delete(store);
                    return true;
                })
                .orElse(false);
    }
}
