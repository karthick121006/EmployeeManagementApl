package com.example.employeemanagement.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="employees")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(min=2,max=100) @Column(nullable=false,length=100) private String name;
 @NotBlank @Email @Column(nullable=false,unique=true,length=150) private String email;
 @NotNull @PositiveOrZero @Column(nullable=false) private Double salary;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="department_id") private Department department;
 public Employee() {}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public Double getSalary(){return salary;} public void setSalary(Double v){salary=v;}
 public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;}
}