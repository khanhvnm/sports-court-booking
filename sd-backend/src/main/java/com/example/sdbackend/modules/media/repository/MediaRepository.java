package com.example.sdbackend.modules.media.repository;

import com.example.sdbackend.modules.media.entity.Media;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediaRepository extends JpaRepository<@NonNull Media, @NonNull Long> {
}
