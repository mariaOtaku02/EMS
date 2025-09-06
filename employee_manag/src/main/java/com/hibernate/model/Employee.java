package com.hibernate.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "employee_table")
@Data  
@NoArgsConstructor   
@AllArgsConstructor  
public class Employee {

    @Id 
    @Column(name = "emp_id")
    private Long id;

    @Column(name = "emp_name", nullable = false)
    private String name; 

    @Column(name = "emp_gender", nullable = false)
    private String gender;

    @Column(name = "emp_age", nullable = false)
    private int age; 

    @Column(name = "emp_designation", nullable = false)
    private String designation; 

    @Column(name = "emp_dept", nullable = false)
    private String departement; 

    @Column(name = "emp_salary", nullable = false)
    private double salary;

    @Column(name = "emp_email", nullable = false, unique = true)
    private String email;

    @Column(name = "emp_pass", nullable = false, unique = true)
    private String password;
    @Column(name = "emp_username", nullable = false, unique = true)
    private String username;

    @Column(name = "emp_contact", nullable = false, unique = true) 
    private String contact;
    @Column(name = "acc_status", nullable = false, unique = true)
    private String accountstatus;
    @Column(nullable=false)
    private String role;
    @Column(nullable=false , name="emp_photo" , columnDefinition = "longblob")
    private byte[]photo;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Leave> leave;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Work> work;

    @JoinColumn(name = "manager_id")
    private Manager manager;

	public String getUsername() {
		// TODO Auto-generated method stub
		return name ;	}
}
