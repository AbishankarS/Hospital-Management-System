package com.examly.springapp.controller;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accountStatusLogs")
public class AccountStatusLogController {

    @Autowired
    private AccountStatusLogService logService;

    @PostMapping
    public ResponseEntity<AccountStatusLog> addLog(@RequestBody AccountStatusLog log) {
        return ResponseEntity.status(201).body(logService.addLog(log));
    }

    @GetMapping
    public ResponseEntity<List<AccountStatusLog>> getAllLogs() {
        return ResponseEntity.ok(logService.getAllLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountStatusLog> getLogById(@PathVariable Long id) {
        return ResponseEntity.ok(logService.getLogById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountStatusLog> updateLog(@PathVariable Long id, @RequestBody AccountStatusLog log) {
        return ResponseEntity.ok(logService.updateLog(id, log));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id) {
        logService.deleteLog(id);
        return ResponseEntity.noContent().build();
    }
}
