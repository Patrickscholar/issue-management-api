package com.example.issue.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Issue {
    @Id
    private String issueId;
    private String issueDescription;
    private String Area_name;
}

