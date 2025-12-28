package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService mappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> addMapping(@RequestBody UserRoleMapping mapping) {
        return ResponseEntity.status(201).body(mappingService.addMapping(mapping));
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllMappings() {
        return ResponseEntity.ok(mappingService.getAllMappings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getMappingById(@PathVariable Long id) {
        return ResponseEntity.ok(mappingService.getMappingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateMapping(@PathVariable Long id, @RequestBody UserRoleMapping mapping) {
        return ResponseEntity.ok(mappingService.updateMapping(id, mapping));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> mappings = mappingService.getMappingsByUserId(userId);
        if (mappings.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getMappingByUserIdAndRoleId(@PathVariable Long userId, @PathVariable Long roleId) {
        return ResponseEntity.ok(mappingService.getMappingByUserIdAndRoleId(userId, roleId));
    }
}
