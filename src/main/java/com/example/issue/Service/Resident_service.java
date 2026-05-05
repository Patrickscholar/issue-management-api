package com.example.issue.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.issue.Entity.Resident;
import com.example.issue.Repository.Resident_repo;
import java.util.List;

@Service
public class Resident_service {
    
    @Autowired
    private Resident_repo resident_repo;
    
    public Resident createResident(Resident resident) {
        return resident_repo.save(resident);
    }
    
    public List<Resident> getAllResidents() {
        return resident_repo.findAll();
    }
    
    public void deleteResident(String id) {
        resident_repo.deleteById(id);
    }
}