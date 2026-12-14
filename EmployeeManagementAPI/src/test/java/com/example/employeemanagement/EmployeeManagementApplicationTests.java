package com.example.employeemanagement;
import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest @ActiveProfiles("test")
class EmployeeManagementApplicationTests {
 @Autowired EmployeeService service; @Autowired DepartmentRepository departments;
 @Test void createsEmployeeAndMapsDepartment(){
  Department d=departments.save(new Department("Engineering"));
  EmployeeRequest r=new EmployeeRequest();r.setName("Harini Test");r.setEmail("harini.test@example.com");r.setSalary(45000.0);r.setDepartmentId(d.getId());
  var saved=service.create(r);assertNotNull(saved.getId());assertEquals("Harini Test",service.getById(saved.getId()).getName());assertEquals("Engineering",saved.getDepartment().getName());
 }
 @Test void missingEmployeeRaisesNotFound(){assertThrows(RuntimeException.class,()->service.getById(99999L));}
}