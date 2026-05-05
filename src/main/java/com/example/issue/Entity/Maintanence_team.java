package com.example.issue.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Maintanence_team {
    @Id
    private String teamId;
    private String Area_name;
    private String Status;
}
