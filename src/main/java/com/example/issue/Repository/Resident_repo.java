package com.example.issue.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.issue.Entity.Resident;

public interface Resident_repo extends JpaRepository<Resident, String> {
    
}
