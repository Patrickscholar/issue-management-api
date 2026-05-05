package com.example.issue.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.issue.Entity.Maintanence_team;

public interface Maintanence_team_repo extends JpaRepository<Maintanence_team, String> {
    
}
