package com.hibernate.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hibernate.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	public List<Employee>findByNameContainingIgnorCase(String name);

	Employee findByUsernameAndPassword(String username, String password);

	Employee findByUsername(String username);

	Employee findByEmail(String email);

	public Optional<Employee> FindByEmail(String email);

	public Object findAllById(Long empid);



}
