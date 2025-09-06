package com.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hibernate.model.Email;

@Repository
public interface EmailRepository extends JpaRepository <Email, Integer>{
	
	

}