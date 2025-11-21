package com.evcoownership.coowner.repository;

import com.evcoownership.coowner.model.Vehicle;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByVin(String vin);
    Optional<Vehicle> findByPlate(String plate);
    List<Vehicle> findByGroupId(Long groupId);
    
    // Eager load Group và group.createdBy để tránh LazyInitializationException khi serialize
    @EntityGraph(attributePaths = {"group.createdBy"})
    @Override
    List<Vehicle> findAll();
    
    @EntityGraph(attributePaths = {"group.createdBy"})
    @Override
    Optional<Vehicle> findById(Long id);
}
