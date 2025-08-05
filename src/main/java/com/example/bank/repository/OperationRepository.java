package com.example.bank.repository;

import com.example.bank.model.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface OperationRepository extends JpaRepository<Operation, Long> {
    @Query("SELECT o FROM Operation o WHERE o.userId = :userId " +
            "AND (:startDate IS NULL OR o.operationDate >= :startDate) " +
            "AND (:endDate IS NULL OR o.operationDate <= :endDate) " +
            "ORDER BY o.operationDate DESC")
    List<Operation> findByUserIdAndDateRange(
            @Param("userId") Long userId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}