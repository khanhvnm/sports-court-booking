package com.example.sdbackend.modules.address.repository;

import com.example.sdbackend.modules.address.entity.Province;
import com.example.sdbackend.modules.address.entity.Ward;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WardRepository extends JpaRepository<@NonNull Ward, @NonNull String> {
    Optional<Ward> findByCode(@NonNull String wardCode);
    Optional<Ward> findByCodeName(@NonNull String wardCodeName);
    Optional<Ward> findByProvinceAndCodeName(@NonNull Province province, @NonNull String wardCodeName);

    List<Ward> findByProvinceCode(@NonNull String provinceCode);
}
