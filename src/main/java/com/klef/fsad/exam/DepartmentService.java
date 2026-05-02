package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DepartmentService 
{
    @Autowired
    private DepartmentRepository repo;

    public void insertDepartment(Department dept) 
    {
        repo.save(dept);
    }

    public boolean deleteDepartment(int id) 
    {
        Optional<Department> d = repo.findById(id);
        if(d.isPresent()) 
        {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}