package com.EmployeeManagement.employeeapp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;



@Entity
@Table(name="employees",indexes ={
    @Index(name="idx_employee_department",columnList="department")
})
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false,length = 50)
  private String firstName;
  @Column(nullable = false,length=50)
  private String lastName;
  @Column(nullable = false,length = 50)
  private String email;
    @Column(nullable = false,length = 15)
  private String phone;
    @Column(nullable = false,length = 50)
  private String department;
    @Column(nullable = false,length = 50)
  private String designation;
  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal salary;

  @Column(nullable = false)
    private LocalDate joiningDate;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
  public Employee(){

  }

  public Long getId(){
    return id;
  }
  public void setId(long id){
    this.id=id;
  }

public String getFirstName(){
    return firstName;
}

public void setFirstName(String firstName){
    this.firstName=firstName;
    
}

public String getLastName(){
    return lastName;
}

public void setLastName(String lastName){
    this.lastName=lastName;
}

public String getEmail(){
    return email;
}

public void setEmail(String email){
    this.email=email;
}


public String getPhone(){
    return phone;
}

public void setPhone(String phone){
    this.phone=phone;
}

public String getDepartment(){
    return department;
}

public void setDepartment(String department){
    this.department=department;

}

public String getDesignation(){
    return designation;
}

public void setDesignation(String designation){
    this.designation=designation;

}

public BigDecimal getSalary(){
    return salary;
}

public void setSalary(BigDecimal salary){
    this.salary=salary;
}

public LocalDate getJoiningDate() 
{ 
    return joiningDate;
}
    public void setJoiningDate(LocalDate joiningDate) 
    { 
        this.joiningDate = joiningDate; 
    }

    
    public LocalDateTime getCreatedAt() 
    { 
        return createdAt;
     }
    public LocalDateTime getUpdatedAt() 
    { 
        return updatedAt; 
    }

}
