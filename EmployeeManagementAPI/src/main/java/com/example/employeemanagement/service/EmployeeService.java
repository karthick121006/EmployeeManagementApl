package com.example.employeemanagement.service;
import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.entity.*;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class EmployeeService {
 private final EmployeeRepository employees; private final DepartmentRepository departments;
 public EmployeeService(EmployeeRepository e,DepartmentRepository d){employees=e;departments=d;}
 public Employee create(EmployeeRequest r){Employee e=new Employee();apply(e,r);return employees.save(e);}
 @Transactional(readOnly=true) public List<Employee> getAll(){return employees.findAll();}
 @Transactional(readOnly=true) public Employee getById(Long id){return employees.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found: "+id));}
 public Employee update(Long id,EmployeeRequest r){Employee e=getById(id);apply(e,r);return employees.save(e);}
 public void delete(Long id){employees.delete(getById(id));}
 @Transactional(readOnly=true) public List<Employee> search(String name){return employees.searchByName(name==null?"":name);}
 private void apply(Employee e,EmployeeRequest r){
  e.setName(r.getName().trim());e.setEmail(r.getEmail().trim().toLowerCase());e.setSalary(r.getSalary());
  if(r.getDepartmentId()==null)e.setDepartment(null);
  else e.setDepartment(departments.findById(r.getDepartmentId()).orElseThrow(()->new ResourceNotFoundException("Department not found: "+r.getDepartmentId())));
 }
}