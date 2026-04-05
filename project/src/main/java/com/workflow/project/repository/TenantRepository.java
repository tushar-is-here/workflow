package com.workflow.project.repository;

import com.workflow.project.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TenantRepository extends JpaRepository<Tenant, String> {
    Optional<Tenant> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByGstNumber(String gstNumber);
}
