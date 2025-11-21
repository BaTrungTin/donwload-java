package com.evcoownership.coowner.repository;

import com.evcoownership.coowner.model.UsageHistory;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface UsageHistoryRepository extends JpaRepository<UsageHistory, Long> {
    // Eager load user, vehicle, booking, checkedInBy, checkedOutBy để tránh LazyInitializationException
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    List<UsageHistory> findByUserId(Long userId);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    List<UsageHistory> findByVehicleId(Long vehicleId);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    List<UsageHistory> findByBookingId(Long bookingId);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    List<UsageHistory> findByUserIdAndStartTimeBetween(Long userId, LocalDateTime start, LocalDateTime end);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    List<UsageHistory> findByVehicleIdAndStartTimeBetween(Long vehicleId, LocalDateTime start, LocalDateTime end);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    @Override
    List<UsageHistory> findAll();
    
    @EntityGraph(attributePaths = {"user", "vehicle", "booking", "checkedInBy", "checkedOutBy"})
    @Override
    java.util.Optional<UsageHistory> findById(Long id);
}

