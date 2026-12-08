package com.example.sdbackend.modules.user.repository;

import com.example.sdbackend.modules.user.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserProfileRepository extends JpaRepository<UserProfile,UUID> {
}
