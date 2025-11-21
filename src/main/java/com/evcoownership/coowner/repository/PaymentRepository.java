package com.evcoownership.coowner.repository;

import com.evcoownership.coowner.model.Payment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // Eager load user và expenseShare để tránh LazyInitializationException
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    List<Payment> findByUserId(Long userId);
    
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    List<Payment> findByExpenseShareId(Long expenseShareId);
    
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    List<Payment> findByUserIdAndStatus(Long userId, String status);
    
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    List<Payment> findByStatus(String status);
    
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    List<Payment> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    @Override
    List<Payment> findAll();
    
    @EntityGraph(attributePaths = {"user", "expenseShare"})
    @Override
    java.util.Optional<Payment> findById(Long id);
}

