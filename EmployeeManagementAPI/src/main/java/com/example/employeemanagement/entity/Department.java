package com.example.employeemanagement.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;
@Entity @Table(name="departments")
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(min=2,max=80) @Column(nullable=false,unique=true,length=80) private String name;
 @JsonIgnore @OneToMany(mappedBy="department") private List<Employee> employees=new ArrayList<>();
 public Department() {}
 public Department(String name){this.name=name;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String name){this.name=name;}
 public List<Employee> getEmployees(){return employees;}
}