package com.example.employeemanagement.repository;
import com.example.employeemanagement.entity.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
 @Query("select e from Employee e where lower(e.name) like lower(concat('%',:keyword,'%'))")
 List<Employee> searchByName(@Param("keyword") String keyword);
 List<Employee> findByDepartmentId(Long departmentId);
}