package com.hibernate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hibernate.model.Employee;
import com.hibernate.model.Work;

@Repository
public interface WorkRepository extends JpaRepository <Work, Long>{
	public List<Work> findByAssignedByManager(Long managerid);
	public List<Work> findByEmployee(Employee employee);
	public List<Work> findByEmployeeId(Long id);
	public List<Work> findByAssignedByAdmin(Long adminid);

}
