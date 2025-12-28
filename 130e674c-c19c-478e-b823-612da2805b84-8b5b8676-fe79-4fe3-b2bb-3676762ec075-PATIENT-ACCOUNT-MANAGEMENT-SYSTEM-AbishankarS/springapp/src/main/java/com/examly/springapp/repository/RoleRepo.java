package com.examly.springapp.repository;

import com.examly.springapp.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {
    Page<Role> findAll(Pageable pageable);
}
