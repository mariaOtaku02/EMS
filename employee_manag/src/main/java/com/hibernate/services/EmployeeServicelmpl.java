package com.hibernate.services;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.model.Employee;
import com.hibernate.model.ResetToken;
import com.hibernate.model.Work;
import com.hibernate.repository.EmployeeRepository;
import com.hibernate.repository.ResetTokenRepository;
import com.hibernate.repository.WorkRepository;


@Service
public class EmployeeServicelmpl implements EmployeeService{
	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired 
	private WorkRepository workRepository ;
	@Autowired
	private ResetTokenRepository resetTokenRepository;

	@Override
	public Employee checkemplogin(String username, String password) {
		return employeeRepository.findByUsernameAndPassword(username, password);
	}

	@Override
	public String registerEmployee(Employee emp) {
		Long eid =generateRandomEmployeeId();
		emp.setId(eid);
		String randomPassword = generateRandomPassword(8);
		emp.setPassword(randomPassword);
		emp.setAccountstatus("panding");
		emp.setRole("Employee");
		
		employeeRepository.save(emp);
		return"Employee Registered successufully";
	}

	@Override
	public String updateEmployeeProfile(Employee emp) {
		employeeRepository.save(emp);
		return "Employee updated successfully";

	}

	@Override
	public Employee findEmployeeById(Long id) {
		return employeeRepository.findById(id).orElse(null);
	}

	@Override
	public Employee findEmployeeByUsername(String username) {
		return employeeRepository.findByUsername(username);
	}

	@Override
	public Employee findEmployeeByEmail(String email) {
		return employeeRepository.findByEmail(email);
	}

	@Override
	public List<Employee> viewAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public String updateAccountStatus(Long empid, String status) {
		Optional<Employee> emp= employeeRepository.findById(empid);
		if (emp.isPresent()) {
			Employee e =new Employee();
			e.setAccountstatus(status);
			employeeRepository.save(e);
			return "Status Update to : " +status;
		}
		return " Employee ID not found";
	}

	@Override
	public List<Work> viewAllAssignedDuties(Long empid) {
		Employee emp=  employeeRepository.findById(empid).orElse(null);
		if(emp !=null) {
			return workRepository.findByEmployee(emp);
		}
		return Collections.emptyList();
	}

	@Override
	public String generateResetToken(String email) {
		Optional <Employee> employee = employeeRepository.FindByEmail(email);
		if(employee.isPresent()) {
			String token = UUID.randomUUID().toString();
			ResetToken rt = new ResetToken();
			rt.setToken(token);
			rt.setEmail(email);
			rt.setCreatedAt(LocalDateTime.now());
			rt.setExpiresAt(LocalDateTime.now().plusMinutes(5));
			
			resetTokenRepository.save(rt);
			return token ;
		}
		return null;
	}

	@Override
	public boolean validationResetToken(String token) {
		Optional <ResetToken> rt= resetTokenRepository.findByToken(token);
		return rt.isPresent() && ! isTokenExpired(token);
	}

	@Override
	public boolean changePassword(Employee employee, String oldPassword, String newPassword) {
		if(employee.getPassword().equals(oldPassword)) {
			employee.setPassword(newPassword);
			employeeRepository.save(employee);
			return true;
		}
		return false;
	}

	@Override
	public void deleteResetToken(String token) {
		resetTokenRepository.deleteByToken(token);
		
	}

	@Override
	public boolean isTokenExpired(String token) {
		 Optional<ResetToken>rt= resetTokenRepository.findByToken(token);
		   if(rt.isPresent()) {
			   return rt.get().getExpiresAt().isBefore(LocalDateTime.now());
		   }
		   return true ;
	}
	
	private long generateRandomEmployeeId() {
		Random random = new Random();
		return 1000 + random.nextInt(9000);
	}
	private String generateRandomPassword(int length) {
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"  ;
		String lower ="abcdefghijklmnopqrstuvwxyz";
		String digits ="123456789";
		String special = "?!@#$*";
		String combined = upper + lower +digits +special ;
		StringBuilder sb= new StringBuilder ();
		Random random =new Random ();
		
		sb.append(upper.charAt(random.nextInt(upper.length())));
		sb.append(lower.charAt(random.nextInt(lower.length())));
		sb.append(digits.charAt(random.nextInt(digits.length())));
		sb.append(special.charAt(random.nextInt(special.length())));
		
		
		for(int i =4 ; i<length ; i++) {
			sb.append(combined.charAt(random.nextInt(combined.length())));
		}
		return sb.toString();
		 
	}

	@Override
	public void updatePassword(String token, String newPassword) {
	   Optional<ResetToken> resetToken =resetTokenRepository.findByToken(token);
		if(resetToken.isPresent() && !isTokenExpired(token)) {
			Employee m = new Employee();
			m.setPassword(newPassword);
			employeeRepository.save(m);
			deleteResetToken(token);
		}
	}

}
