package com.example.issue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.issue.Entity.Issue;
import com.example.issue.Service.Issue_service;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/issues")
public class Issue_controller {

    @Autowired
    private Issue_service issue_service;

    @PostMapping
    public Issue createIssue(@RequestBody Issue issue) {
        return issue_service.createIssue(issue);
    }

    @GetMapping
    public List<Issue> getAllIssues() {
        return issue_service.getAllIssues();
    }

    @DeleteMapping("/{id}")
    public void deleteIssue(@PathVariable String id) {
        issue_service.deleteIssue(id);
    }
}