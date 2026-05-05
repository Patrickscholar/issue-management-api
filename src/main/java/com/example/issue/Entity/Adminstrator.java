package com.example.issue.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
  
@Data
@Entity
public class Adminstrator {
    @Id
    private String adminstratorId;
    private String adminstratorName;
    private String adminstratorPassword;
}