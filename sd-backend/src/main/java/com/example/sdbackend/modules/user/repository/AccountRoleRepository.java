package com.example.sdbackend.modules.user.repository;

import com.example.sdbackend.modules.user.entity.AccountRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountRoleRepository extends JpaRepository<AccountRole, UUID> {
}
