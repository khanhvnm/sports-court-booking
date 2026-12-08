package com.example.sdbackend.modules.court.repository;

import com.example.sdbackend.modules.court.entity.PriceSlot;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceSlotRepository extends JpaRepository<@NonNull PriceSlot, @NonNull Long> {
}
