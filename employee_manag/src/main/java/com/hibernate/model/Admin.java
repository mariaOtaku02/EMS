package com.hibernate.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "admin_table")
@Data  
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

	public String getUsername() {
		return email;
	}
}
