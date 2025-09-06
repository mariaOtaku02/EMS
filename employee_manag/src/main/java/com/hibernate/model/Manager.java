package com.hibernate.model;

import java.util.List;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "manager_table")
@Data               
@NoArgsConstructor  
@AllArgsConstructor 
public class Manager {

    @Id
    @Column(name = "manager_id")
    private Long id;

    @Column(name = "manager_name", nullable = false)
    private String name;

    @Column(name = "manager_email", nullable = false, unique = true)
    private String email;

    @Column(name = "manager_password", nullable = false, unique = true)
    private String password;

    @Column(name = "manager_dept", nullable = false)
    private String departement;

    @Column(name = "manager_contact", nullable = false, unique = true)
    private String contact;

    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL)
    private List<Employee> employees;

    @OneToMany(mappedBy = "assignedByManager  " , cascade = CascadeType.ALL)
    private List<Work> workAssinged;

	public String getUsername() {
		return name;
	}
}
