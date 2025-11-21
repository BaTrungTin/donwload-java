package com.evcoownership.coowner.repository;

import com.evcoownership.coowner.model.Dispute;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisputeRepository extends JpaRepository<Dispute, Long> {
    // Eager load group, createdBy, resolvedBy để tránh LazyInitializationException
    @EntityGraph(attributePaths = {"group", "createdBy", "resolvedBy"})
    List<Dispute> findByGroupId(Long groupId);
    
    @EntityGraph(attributePaths = {"group", "createdBy", "resolvedBy"})
    List<Dispute> findByStatus(String status);
    
    @EntityGraph(attributePaths = {"group", "createdBy", "resolvedBy"})
    List<Dispute> findByCreatedById(Long userId);
    
    @EntityGraph(attributePaths = {"group", "createdBy", "resolvedBy"})
    @Override
    List<Dispute> findAll();
    
    @EntityGraph(attributePaths = {"group", "createdBy", "resolvedBy"})
    @Override
    java.util.Optional<Dispute> findById(Long id);
}

