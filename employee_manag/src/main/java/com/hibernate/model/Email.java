package com.hibernate.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="email_details")
@Data
@NoArgsConstructor          
@AllArgsConstructor         


public class Email {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id ;
	@Column(nullable = false)
	private String reciepent ;
	 @Column(nullable = false)
	private String subject ; 
	 @Column(nullable = false, length =1000)
	private String message ;
	 @Column(nullable = false)
	private LocalDateTime sentAt;
	 @Column(nullable = false)
	private String status ;
	

}
