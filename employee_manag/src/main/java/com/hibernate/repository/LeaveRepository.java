package com.hibernate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hibernate.model.Leave;

@Repository
public interface LeaveRepository extends JpaRepository <Leave, Integer>{
	public List<Leave>findByEmployeeId(Long id);
	public List<Leave>findByStatus(String status);
	public List<Leave>findByManagerId(Long mid);
	

}
