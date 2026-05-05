package com.example.issue.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.issue.Entity.Adminstrator;

public interface Administrator_repo extends JpaRepository<Adminstrator, String> {

} 
