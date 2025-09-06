package com.hibernate.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "work_table")
@Data               
@NoArgsConstructor  
@AllArgsConstructor 
public class Work {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name="manager_id")
    private Manager manager;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 5000)
    private String description;

    @ManyToOne
    @JoinColumn(name = "emp_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "assigned_by_manager") 
    private Manager assignedByManager;

    @ManyToOne
    @JoinColumn(name = "assigned_by_admin")   
    private Admin assignedByAdmin;
}
