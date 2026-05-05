package com.example.issue.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.issue.Entity.Adminstrator;
import com.example.issue.Repository.Administrator_repo;
import java.util.List;

@Service
public class Administrator_service {
    
    @Autowired
    private Administrator_repo administrator_repo;
    
    public Adminstrator createAdministrator(Adminstrator administrator) {
        return administrator_repo.save(administrator);
    }
    
    public List<Adminstrator> getAllAdministrators() {
        return administrator_repo.findAll();
    }
    
    public void deleteAdministrator(String id) {
        administrator_repo.deleteById(id);
    }
}