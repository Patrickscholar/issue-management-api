package com.example.issue.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.issue.Entity.Maintanence_team;
import com.example.issue.Repository.Maintanence_team_repo;
import java.util.List;

@Service
public class Maintanence_team_service {
    
    @Autowired
    private Maintanence_team_repo maintanence_team_repo;
    
    public Maintanence_team createTeam(Maintanence_team team) {
        return maintanence_team_repo.save(team);
    }
    
    public List<Maintanence_team> getAllTeams() {
        return maintanence_team_repo.findAll();
    }
    
    public void deleteTeam(String id) {
        maintanence_team_repo.deleteById(id);
    }
}