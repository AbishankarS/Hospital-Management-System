package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountRepo userRepo;

    @Override
    public UserAccount addUser(UserAccount userAccount) {
        return userRepo.save(userAccount);
    }

    @Override
    public List<UserAccount> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public UserAccount getUserById(Long id) {
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public UserAccount updateUser(Long id, UserAccount userAccount) {
        UserAccount existing = getUserById(id);
        existing.setUsername(userAccount.getUsername());
        existing.setEmail(userAccount.getEmail());
        existing.setPhone(userAccount.getPhone());
        existing.setStatus(userAccount.getStatus());
        existing.setPasswordHash(userAccount.getPasswordHash());
        return userRepo.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}
