package com.example.employeemanagement.controller;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.service.DepartmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/departments")
public class DepartmentController {
 private final DepartmentService service;
 public DepartmentController(DepartmentService s){service=s;}
 public record DepartmentRequest(@NotBlank @Size(min=2,max=80) String name){}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Department create(@Valid @RequestBody DepartmentRequest r){return service.create(new Department(r.name()));}
 @GetMapping public List<Department> all(){return service.getAll();}
 @GetMapping("/{id}") public Department one(@PathVariable Long id){return service.getById(id);}
}