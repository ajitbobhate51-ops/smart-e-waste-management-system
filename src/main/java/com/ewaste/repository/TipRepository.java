package com.ewaste.repository;

import com.ewaste.model.RecyclingTip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipRepository extends JpaRepository<RecyclingTip, Long> {
}