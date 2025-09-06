package com.hibernate.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.model.Employee;
import com.hibernate.model.Manager;
import com.hibernate.model.ResetToken;
import com.hibernate.repository.EmployeeRepository;
import com.hibernate.repository.ManagerRepository;
import com.hibernate.repository.ResetTokenRepository;

@Service
public class ManagerServicelmpl implements ManagerService{
	@Autowired
	private ManagerRepository managerRepository;
	@Autowired
	private EmployeeRepository employeeRepository ;
	@Autowired
	private ResetTokenRepository resetTokenRepository ;
		
	

	@Override
	public Manager checkmanagerlogin(String username, String password) {
		return managerRepository.findByUsernameAndPassword(username, password);

	}

	@Override
	public Manager findManagerById(Long id) {
	    return managerRepository.findById(id).orElse(null);
	}
	@Override
	public Manager findManagerByUsername(String username) {
		return managerRepository.findByUsername(username);
	}

	@Override
	public Manager findManagerByEmail(String email) {
		return managerRepository.findByEmail(email);
	}

	@Override
	public List<Manager> viewAlManagers() {
		return managerRepository.findAll();
	}

	@Override
	public List<Manager> viewAllEmployees() {
	    return managerRepository.findAll();
	}

	@Override
	public String updateEmployeeAccountStatus(Long employeeid, String status) {
		Optional<Employee> emp = employeeRepository.findById(employeeid);
		if (emp.isPresent()) {
			Employee e =  new Employee();
			e.setAccountstatus(status);
			employeeRepository.save(e);
			return "Employee Account Status updated successfully";
			
		}
		else {
			return "employee D not found";
		}
	}


	@Override
	public String generateResetToken(String email) {
		Optional <Manager> manager = managerRepository.FindByEmail(email);
		if(manager.isPresent()) {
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
	public boolean changePassword(Manager manager, String oldPassword, String newPassword) {
		if(manager.getPassword().equals(oldPassword)) {
			manager.setPassword(newPassword);
			managerRepository.save(manager);
			return true;
		}
		return false;
	}
	
	public void updatePassword(String token , String newPassword){
		Optional<ResetToken> resetToken =resetTokenRepository.findByToken(token);
		if(resetToken.isPresent() && !isTokenExpired(token)) {
			Manager m = new Manager();
			m.setPassword(newPassword);
			managerRepository.save(m);
			deleteResetToken(token);
		}
		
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

}
