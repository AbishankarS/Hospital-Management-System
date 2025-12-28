package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {

    @Autowired
    private AccountStatusLogRepo logRepo;

    @Override
    public AccountStatusLog addLog(AccountStatusLog log) {
        return logRepo.save(log);
    }

    @Override
    public List<AccountStatusLog> getAllLogs() {
        return logRepo.findAll();
    }

    @Override
    public AccountStatusLog getLogById(Long id) {
        return logRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("AccountStatusLog not found with id: " + id));
    }

    @Override
    public AccountStatusLog updateLog(Long id, AccountStatusLog log) {
        AccountStatusLog existing = getLogById(id);
        // Copy fields
        existing.setStatus(log.getStatus());
        existing.setUserAccount(log.getUserAccount());
        return logRepo.save(existing);
    }

    @Override
    public void deleteLog(Long id) {
        logRepo.deleteById(id);
    }
}
