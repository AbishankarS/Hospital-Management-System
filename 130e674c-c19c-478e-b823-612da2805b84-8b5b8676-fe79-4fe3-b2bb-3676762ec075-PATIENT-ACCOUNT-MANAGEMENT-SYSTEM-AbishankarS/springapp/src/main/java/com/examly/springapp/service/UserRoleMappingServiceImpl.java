package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo mappingRepo;

    @Override
    public UserRoleMapping addMapping(UserRoleMapping mapping) {
        return mappingRepo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAllMappings() {
        return mappingRepo.findAll();
    }

    @Override
    public UserRoleMapping getMappingById(Long id) {
        return mappingRepo.findById(id).orElseThrow(() -> new RuntimeException("Mapping not found"));
    }

    @Override
    public UserRoleMapping updateMapping(Long id, UserRoleMapping mapping) {
        UserRoleMapping existing = getMappingById(id);
        existing.setUser(mapping.getUser());
        existing.setRole(mapping.getRole());
        return mappingRepo.save(existing);
    }

    @Override
    public List<UserRoleMapping> getMappingsByUserId(Long userId) {
        return mappingRepo.findAll().stream()
                .filter(m -> m.getUser().getId().equals(userId))
                .toList();
    }

    @Override
    public UserRoleMapping getMappingByUserIdAndRoleId(Long userId, Long roleId) {
        return mappingRepo.findAll().stream()
                .filter(m -> m.getUser().getId().equals(userId) && m.getRole().getId().equals(roleId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Mapping not found"));
    }
}
