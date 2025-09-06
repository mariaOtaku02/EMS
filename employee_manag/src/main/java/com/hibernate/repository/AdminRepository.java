package com.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hibernate.model.Admin;

@Repository
public interface AdminRepository extends JpaRepository <Admin, Integer>{
	public Admin findByUsernameAndPasword(String username , String password);

}
