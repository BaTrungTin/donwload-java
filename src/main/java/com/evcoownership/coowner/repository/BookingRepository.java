package com.evcoownership.coowner.repository;

import com.evcoownership.coowner.model.Booking;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Eager load user, vehicle, group để tránh LazyInitializationException
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByVehicleId(Long vehicleId);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByUserId(Long userId);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByGroupId(Long groupId);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByUserIdAndStatus(Long userId, String status);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByVehicleIdAndStatus(Long vehicleId, String status);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByVehicleIdAndStartTimeLessThanEqualAndEndTimeGreaterThanEqual(Long vehicleId, LocalDateTime end, LocalDateTime start);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    List<Booking> findByVehicleIdAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualAndStatusIn(Long vehicleId, LocalDateTime end, LocalDateTime start, List<String> statuses);
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    @Override
    List<Booking> findAll();
    
    @EntityGraph(attributePaths = {"user", "vehicle", "group"})
    @Override
    java.util.Optional<Booking> findById(Long id);
}


