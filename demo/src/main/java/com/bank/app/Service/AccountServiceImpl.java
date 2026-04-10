package com.bank.app.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.app.Entity.Account;
import com.bank.app.Entity.User;
import com.bank.app.Repository.AccountRepository;
import com.bank.app.Repository.UserRepository;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;




    @Override
    public Account createAccount(Long userId){
        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User Not Found"));
        Account account = new Account();
        account.setUser(user);
        account.setBalance(0.0);

        return accountRepository.save(account);

    }

}
