package com.example.employeemanagement.dto;
import jakarta.validation.constraints.*;
public class EmployeeRequest {
 @NotBlank(message="Name is required") @Size(min=2,max=100) private String name;
 @NotBlank(message="Email is required") @Email private String email;
 @NotNull @PositiveOrZero private Double salary;
 private Long departmentId;
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public Double getSalary(){return salary;} public void setSalary(Double v){salary=v;}
 public Long getDepartmentId(){return departmentId;} public void setDepartmentId(Long v){departmentId=v;}
}