package com.example.issue.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Resident {
    @Id
    private String Area_name;
    private String residentName;
    private String issueDescription;
}
