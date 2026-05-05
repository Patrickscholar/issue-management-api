package com.example.issue.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.issue.Entity.Issue;
import com.example.issue.Repository.Issue_repo;
import java.util.List;

@Service
public class Issue_service {
    
    @Autowired
    private Issue_repo issue_repo;
    
    public Issue createIssue(Issue issue) {
        return issue_repo.save(issue);
    }
    
    public List<Issue> getAllIssues() {
        return issue_repo.findAll();
    }
    
    public void deleteIssue(String id) {
        issue_repo.deleteById(id);
    }
}