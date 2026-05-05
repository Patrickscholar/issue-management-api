package com.example.issue.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.issue.Entity.Adminstrator;
import com.example.issue.Service.Administrator_service;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/administrators")
public class Administrator_controller {

    @Autowired
    private Administrator_service administrator_service;

    @PostMapping
    public Adminstrator createAdministrator(@RequestBody Adminstrator administrator) {
        return administrator_service.createAdministrator(administrator);
    }

    @GetMapping
    public List<Adminstrator> getAllAdministrators() {
        return administrator_service.getAllAdministrators();
    }

    @DeleteMapping("/{id}")
    public void deleteAdministrator(@PathVariable String id) {
        administrator_service.deleteAdministrator(id);
    }
}