package com.example.auth_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auth_api.entities.ProcessingLog;

@Repository
public interface TransformRepository extends JpaRepository<ProcessingLog, String> {
    
}
