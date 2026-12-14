package com.example.employeemanagement.service;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class DepartmentService {
 private final DepartmentRepository repo;
 public DepartmentService(DepartmentRepository r){repo=r;}
 public Department create(Department d){if(repo.existsByNameIgnoreCase(d.getName()))throw new IllegalArgumentException("Department already exists.");return repo.save(d);}
 @Transactional(readOnly=true) public List<Department> getAll(){return repo.findAll();}
 @Transactional(readOnly=true) public Department getById(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Department not found: "+id));}
}