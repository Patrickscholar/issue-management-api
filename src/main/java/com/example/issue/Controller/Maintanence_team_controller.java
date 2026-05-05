package com.example.issue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.issue.Entity.Maintanence_team;
import com.example.issue.Service.Maintanence_team_service;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/maintenance-teams")
public class Maintanence_team_controller {

    @Autowired
    private Maintanence_team_service maintanence_team_service;

    @PostMapping
    public Maintanence_team createTeam(@RequestBody Maintanence_team team) {
        return maintanence_team_service.createTeam(team);
    }

    @GetMapping
    public List<Maintanence_team> getAllTeams() {
        return maintanence_team_service.getAllTeams();
    }

    @DeleteMapping("/{id}")
    public void deleteTeam(@PathVariable String id) {
        maintanence_team_service.deleteTeam(id);
    }
}