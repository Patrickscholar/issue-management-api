package com.example.issue.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.issue.Entity.Issue;

public interface Issue_repo extends JpaRepository<Issue, String> {
}
