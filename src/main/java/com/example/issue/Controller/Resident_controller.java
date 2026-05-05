package com.example.issue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.issue.Entity.Resident;
import com.example.issue.Service.Resident_service;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/residents")
public class Resident_controller {

    @Autowired
    private Resident_service resident_service;

    @PostMapping
    public Resident createResident(@RequestBody Resident resident) {
        return resident_service.createResident(resident);
    }

    @GetMapping
    public List<Resident> getAllResidents() {
        return resident_service.getAllResidents();
    }

    @DeleteMapping("/{id}")
    public void deleteResident(@PathVariable String id) {
        resident_service.deleteResident(id);
    }
}