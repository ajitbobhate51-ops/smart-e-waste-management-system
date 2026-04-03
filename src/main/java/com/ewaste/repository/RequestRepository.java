package com.ewaste.repository;

import com.ewaste.model.EwasteRequest;
import com.ewaste.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RequestRepository extends JpaRepository<EwasteRequest, Long> {
    List<EwasteRequest> findByUser(User user);
    List<EwasteRequest> findByStatus(String status);
    long countByStatus(String status);
}